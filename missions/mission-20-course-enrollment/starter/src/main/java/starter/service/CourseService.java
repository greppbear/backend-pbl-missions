package starter.service;

import starter.dto.course.CreateCourseRequest;
import starter.dto.enrollment.EnrollRequest;
import starter.repository.CourseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CourseService {
    @SuppressWarnings("unused")
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public ResponseEntity<?> createCourse(CreateCourseRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.capacity() < 1) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST"));
        }
        return notImplemented("TODO: 강좌 생성과 201 응답을 구현하세요.");
    }

    public ResponseEntity<?> getCourse(Long courseId) {
        return notImplemented("TODO: 강좌 조회와 enrolledCount 응답을 구현하세요.");
    }

    public ResponseEntity<?> enroll(Long courseId, EnrollRequest request) {
        if (request == null || request.studentId() == null) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST"));
        }
        return notImplemented("TODO: 중복 신청, 정원 초과, 정상 등록 규칙을 구현하세요.");
    }

    public ResponseEntity<?> cancel(Long courseId, Long studentId) {
        return notImplemented("TODO: 수강 취소와 204/404 규칙을 구현하세요.");
    }

    private ResponseEntity<?> notImplemented(String message) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of(
                "code", "NOT_IMPLEMENTED",
                "message", message
        ));
    }
}
