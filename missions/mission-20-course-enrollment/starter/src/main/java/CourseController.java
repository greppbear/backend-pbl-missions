package starter;

import lombok.RequiredArgsConstructor;
import starter.dto.course.CreateCourseRequest;
import starter.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody(required = false) CreateCourseRequest request) {
        return courseService.createCourse(request);
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<?> getCourse(@PathVariable Long courseId) {
        return courseService.getCourse(courseId);
    }
}
