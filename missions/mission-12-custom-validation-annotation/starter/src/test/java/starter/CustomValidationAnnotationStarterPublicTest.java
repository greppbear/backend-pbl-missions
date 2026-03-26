package starter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = CustomValidationAnnotationApplication.class)
@AutoConfigureMockMvc
class CustomValidationAnnotationStarterPublicTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void rejectsPercentAndAmountTogether() throws Exception {
        mockMvc.perform(post("/promotions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"spring promo\",\"discountPercent\":10,\"discountAmount\":1000,\"startDate\":\"2026-04-01\",\"endDate\":\"2026-04-30\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsWhenNoDiscountProvided() throws Exception {
        mockMvc.perform(post("/promotions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"spring promo\",\"discountPercent\":null,\"discountAmount\":null,\"startDate\":\"2026-04-01\",\"endDate\":\"2026-04-30\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsWhenStartDateIsAfterEndDate() throws Exception {
        mockMvc.perform(post("/promotions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"spring promo\",\"discountPercent\":10,\"discountAmount\":null,\"startDate\":\"2026-05-01\",\"endDate\":\"2026-04-30\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void acceptsValidPromotion() throws Exception {
        mockMvc.perform(post("/promotions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"spring promo\",\"discountPercent\":10,\"discountAmount\":null,\"startDate\":\"2026-04-01\",\"endDate\":\"2026-04-30\"}"))
                .andExpect(status().isCreated());
    }
}
