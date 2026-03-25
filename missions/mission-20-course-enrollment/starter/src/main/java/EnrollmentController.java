package starter;

import starter.dto.enrollment.EnrollRequest;
import starter.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses/{courseId}/enrollments")
public class EnrollmentController {
    private final CourseService courseService;

    public EnrollmentController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<?> enroll(@PathVariable Long courseId, @RequestBody(required = false) EnrollRequest request) {
        return courseService.enroll(courseId, request);
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<?> cancel(@PathVariable Long courseId, @PathVariable Long studentId) {
        return courseService.cancel(courseId, studentId);
    }
}
