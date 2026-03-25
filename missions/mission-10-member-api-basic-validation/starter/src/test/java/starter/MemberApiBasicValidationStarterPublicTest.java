package starter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = MemberApiBasicValidationApplication.class)
@AutoConfigureMockMvc
class MemberApiBasicValidationStarterPublicTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void signupRejectsInvalidEmail() throws Exception {
        mockMvc.perform(post("/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"kim\",\"email\":\"invalid\",\"age\":20}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void signupRejectsTooYoungAge() throws Exception {
        mockMvc.perform(post("/members")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"kim\",\"email\":\"young@test.com\",\"age\":10}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void duplicateEmailReturnsConflict() throws Exception {
        String body = "{\"name\":\"kim\",\"email\":\"kim@test.com\",\"age\":20}";
        mockMvc.perform(post("/members").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated());
        mockMvc.perform(post("/members").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isConflict());
    }
}
