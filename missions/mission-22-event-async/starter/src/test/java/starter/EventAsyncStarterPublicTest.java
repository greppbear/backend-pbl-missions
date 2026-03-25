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

@SpringBootTest(classes = EventAsyncApplication.class)
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class EventAsyncStarterPublicTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @Order(1)
    void invalidOrderReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productName\":\"\",\"quantity\":0}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @Order(2)
    void createOrderReturnsFast_listenersRunAsync() throws Exception {
        // 주문 생성 응답은 리스너의 sleep(1000ms)을 기다리지 않고 즉시 반환
        long start = System.currentTimeMillis();
        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productName\":\"laptop\",\"quantity\":2}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("CREATED"));
        long elapsed = System.currentTimeMillis() - start;

        assertTrue(elapsed < 500,
                "비동기: 주문 응답은 500ms 이내여야 합니다 (리스너가 1000ms sleep 중이므로). 실제: " + elapsed + "ms");
    }

    @Test
    @Order(3)
    void asyncNotificationIsCreatedAfterDelay() throws Exception {
        // 리스너가 1000ms sleep 후 알림 생성 → 충분히 대기
        Thread.sleep(2000);

        mockMvc.perform(get("/notifications"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].orderId").value(1))
                .andExpect(jsonPath("$[0].message").isString());
    }

    @Test
    @Order(4)
    void asyncAuditLogIsCreatedAfterDelay() throws Exception {
        mockMvc.perform(get("/audit-logs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].action").value("ORDER_CREATED"))
                .andExpect(jsonPath("$[0].orderId").value(1));
    }

    @Test
    @Order(5)
    void getOrderReturnsOrder() throws Exception {
        mockMvc.perform(get("/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productName").value("laptop"));
    }

    @Test
    @Order(6)
    void getNonExistentOrderReturns404() throws Exception {
        mockMvc.perform(get("/orders/999"))
                .andExpect(status().isNotFound());
    }
}
