package starter;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(classes = TodoJpaApplication.class)
@AutoConfigureMockMvc
class TodoJpaStarterPublicTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void createRejectsTooLongTitle() throws Exception {
        String longTitle = "a".repeat(101);
        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"" + longTitle + "\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void completeTwiceReturnsConflict() throws Exception {
        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"t\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(patch("/todos/1/complete")).andExpect(status().isOk());
        mockMvc.perform(patch("/todos/1/complete")).andExpect(status().isConflict());
    }
}
