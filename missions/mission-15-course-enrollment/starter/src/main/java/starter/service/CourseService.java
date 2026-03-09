package starter.service;

import starter.dto.course.CreateCourseRequest;
import starter.dto.enrollment.EnrollRequest;
import starter.model.Course;
import starter.repository.CourseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public ResponseEntity<?> createCourse(CreateCourseRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.capacity() < 1) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST"));
        }
        Course course = courseRepository.saveCourse(request.name().trim(), request.capacity());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("id", course.id(), "name", course.name(), "capacity", course.capacity()));
    }

    public ResponseEntity<?> getCourse(Long courseId) {
        Course course = courseRepository.findCourse(courseId);
        if (course == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("code", "NOT_FOUND"));
        }
        int enrolledCount = courseRepository.enrolledCount(courseId);
        return ResponseEntity.ok(Map.of(
                "id", course.id(),
                "name", course.name(),
                "capacity", course.capacity(),
                "enrolledCount", enrolledCount));
    }

    public ResponseEntity<?> enroll(Long courseId, EnrollRequest request) {
        Course course = courseRepository.findCourse(courseId);
        if (course == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("code", "NOT_FOUND"));
        }
        if (request == null || request.studentId() == null) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST"));
        }

        Set<Long> students = courseRepository.students(courseId);
        if (students.contains(request.studentId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("code", "DUPLICATE_ENROLLMENT"));
        }
        if (students.size() >= course.capacity()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("code", "CAPACITY_EXCEEDED"));
        }

        students.add(request.studentId());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("courseId", courseId, "studentId", request.studentId()));
    }

    public ResponseEntity<?> cancel(Long courseId, Long studentId) {
        Set<Long> students = courseRepository.students(courseId);
        if (students == null || !students.contains(studentId)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("code", "NOT_FOUND"));
        }
        students.remove(studentId);
        return ResponseEntity.noContent().build();
    }
}
