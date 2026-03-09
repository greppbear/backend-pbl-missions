package starter.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<?> handleDuplicateEmail(DuplicateEmailException ex) {
        return ResponseEntity.status(409)
                .body(Map.of(
                        "code", "DUPLICATE_EMAIL",
                        "message", "email already exists",
                        "timestamp", Instant.now().toString()));
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<?> handleApiException(ApiException ex) {
        return ResponseEntity.status(ex.status())
                .body(Map.of(
                        "code", ex.code(),
                        "message", ex.getMessage(),
                        "timestamp", Instant.now().toString()));
    }
}
