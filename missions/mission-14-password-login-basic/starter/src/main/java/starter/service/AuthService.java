package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.dto.auth.LoginRequest;
import starter.dto.auth.SignupRequest;
import starter.repository.AppUserRepository;

import java.util.Map;

@Service
public class AuthService {
    private final AppUserRepository appUserRepository;

    public AuthService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    public ResponseEntity<?> signup(SignupRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(Map.of("code", "NOT_IMPLEMENTED", "message", "TODO: 비밀번호 인코딩과 회원가입을 구현하세요."));
    }

    public ResponseEntity<?> login(LoginRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(Map.of("code", "NOT_IMPLEMENTED", "message", "TODO: 로그인 검증과 인증 응답을 구현하세요."));
    }
}
