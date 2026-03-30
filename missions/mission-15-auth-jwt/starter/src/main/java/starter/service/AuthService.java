package starter.service;

import starter.dto.auth.LoginRequest;
import starter.dto.auth.SignupRequest;
import starter.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {
    @SuppressWarnings("unused")
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ResponseEntity<?> signup(SignupRequest request) {
        if (request == null || invalidEmail(request.email()) || request.password() == null
                || request.password().length() < 8 || request.password().length() > 30) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST"));
        }
        return notImplemented("TODO: 회원가입 저장과 중복 이메일 규칙을 구현하세요.");
    }

    public ResponseEntity<?> login(LoginRequest request) {
        if (request == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("code", "UNAUTHORIZED"));
        }
        return notImplemented("TODO: 로그인 검증과 토큰 발급을 구현하세요.");
    }

    public ResponseEntity<?> me(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("code", "UNAUTHORIZED"));
        }
        return notImplemented("TODO: Bearer 토큰 해석과 /me 응답을 구현하세요.");
    }

    private ResponseEntity<?> notImplemented(String message) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of(
                "code", "NOT_IMPLEMENTED",
                "message", message
        ));
    }

    private boolean invalidEmail(String email) {
        return email == null || !email.contains("@") || email.startsWith("@") || email.endsWith("@");
    }
}
