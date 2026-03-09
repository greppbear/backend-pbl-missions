package starter;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(classes = BoardApplication.class)
@AutoConfigureMockMvc
class BoardStarterPublicTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void createRejectsBlankContent() throws Exception {
        mockMvc.perform(post("/posts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"t\",\"content\":\" \"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createAndDeleteWorks() throws Exception {
        mockMvc.perform(post("/posts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"hello\",\"content\":\"world\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/posts/1"))
                .andExpect(status().isNoContent());
    }
}
