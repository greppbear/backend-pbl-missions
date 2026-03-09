package starter;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(classes = BoardPaginationApplication.class)
@AutoConfigureMockMvc
class BoardPaginationStarterPublicTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void invalidSizeReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/posts").param("size", "0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void responseContainsPagingFields() throws Exception {
        mockMvc.perform(get("/posts").param("page", "0").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").exists())
                .andExpect(jsonPath("$.hasNext").exists());
    }
}
