package starter;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(classes = CourseEnrollmentApplication.class)
@AutoConfigureMockMvc
class CourseEnrollmentStarterPublicTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void duplicateEnrollmentReturnsConflict() throws Exception {
        mockMvc.perform(post("/courses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"spring\",\"capacity\":2}"))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/courses/1/enrollments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"studentId\":100}"))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/courses/1/enrollments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"studentId\":100}"))
                .andExpect(status().isConflict());
    }

    @Test
    void getCourseReturnsEnrolledCount() throws Exception {
        mockMvc.perform(post("/courses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"jpa\",\"capacity\":2}"))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/courses/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.enrolledCount").exists());
    }
}
