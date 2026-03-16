package starter;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(classes = ProductCacheApplication.class)
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CacheStarterPublicTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @Order(1)
    void invalidPriceReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"p\",\"price\":-1}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Order(2)
    void createProductReturnsCreated() throws Exception {
        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"mouse\",\"price\":25000}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("mouse"));
    }

    @Test
    @Order(3)
    void firstGetIsSlow_secondGetIsFast_cacheHit() throws Exception {
        // 첫 번째 조회: 캐시 미스 → 저장소 접근 (sleep 1000ms) → 느림
        long start1 = System.currentTimeMillis();
        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("mouse"));
        long elapsed1 = System.currentTimeMillis() - start1;

        // 두 번째 조회: 캐시 적중 → 저장소 접근 없음 → 빠름
        long start2 = System.currentTimeMillis();
        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("mouse"));
        long elapsed2 = System.currentTimeMillis() - start2;

        assertTrue(elapsed1 >= 500, "캐시 미스: 첫 번째 조회는 500ms 이상이어야 합니다 (실제: " + elapsed1 + "ms)");
        assertTrue(elapsed2 < 500, "캐시 적중: 두 번째 조회는 500ms 미만이어야 합니다 (실제: " + elapsed2 + "ms)");
    }

    @Test
    @Order(4)
    void updateEvictsCache_nextGetIsSlowAgain() throws Exception {
        // 수정 → 캐시 무효화
        mockMvc.perform(put("/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"keyboard\",\"price\":89000}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("keyboard"));

        // 수정 후 조회: 캐시가 제거되었으므로 다시 느림
        long start = System.currentTimeMillis();
        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("keyboard"))
                .andExpect(jsonPath("$.price").value(89000));
        long elapsed = System.currentTimeMillis() - start;

        assertTrue(elapsed >= 500, "캐시 무효화 후 조회는 500ms 이상이어야 합니다 (실제: " + elapsed + "ms)");
    }

    @Test
    @Order(5)
    void deleteEvictsCacheAndReturnsNotFound() throws Exception {
        mockMvc.perform(delete("/products/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/products/1"))
                .andExpect(status().isNotFound());
    }
}
