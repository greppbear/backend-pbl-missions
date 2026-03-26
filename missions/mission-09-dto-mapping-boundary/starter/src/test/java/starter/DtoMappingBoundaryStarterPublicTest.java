package starter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = DtoMappingBoundaryApplication.class)
@AutoConfigureMockMvc
class DtoMappingBoundaryStarterPublicTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void listReturnsSummaryDtoWithoutInternalFields() throws Exception {
        mockMvc.perform(get("/posts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").exists())
                .andExpect(jsonPath("$[0].authorName").exists())
                .andExpect(jsonPath("$[0].createdAt").exists())
                .andExpect(jsonPath("$[0].content").doesNotExist())
                .andExpect(jsonPath("$[0].authorEmail").doesNotExist())
                .andExpect(jsonPath("$[0].internalNote").doesNotExist());
    }

    @Test
    void detailReturnsDetailDtoWithAuthorName() throws Exception {
        mockMvc.perform(get("/posts/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("DTO boundary intro"))
                .andExpect(jsonPath("$.content").exists())
                .andExpect(jsonPath("$.authorName").value("alice"))
                .andExpect(jsonPath("$.authorEmail").doesNotExist())
                .andExpect(jsonPath("$.internalNote").doesNotExist());
    }

    @Test
    void missingPostReturns404() throws Exception {
        mockMvc.perform(get("/posts/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("POST_NOT_FOUND"))
                .andExpect(jsonPath("$.message").value("post not found"));
    }
}
