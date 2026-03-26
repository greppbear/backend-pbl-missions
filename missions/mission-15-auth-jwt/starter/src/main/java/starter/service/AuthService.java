package starter.service;

import starter.dto.auth.LoginRequest;
import starter.dto.auth.SignupRequest;
import starter.model.User;
import starter.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.Map;

@Service
public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ResponseEntity<?> signup(SignupRequest request) {
        if (request == null || invalidEmail(request.email()) || request.password() == null
                || request.password().length() < 8 || request.password().length() > 30) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST"));
        }
        if (userRepository.existsByEmail(request.email())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("code", "DUPLICATE_EMAIL"));
        }

        User user = userRepository.save(request.email(), "HASHED_" + request.password());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", user.id(), "email", user.email()));
    }

    public ResponseEntity<?> login(LoginRequest request) {
        if (request == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("code", "UNAUTHORIZED"));
        }

        User user = userRepository.findByEmail(request.email());
        if (user == null || !("HASHED_" + request.password()).equals(user.passwordHash())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("code", "UNAUTHORIZED"));
        }

        long expiresIn = 3600L;
        String tokenRaw = user.id() + ":" + user.email() + ":" + Instant.now().plusSeconds(expiresIn);
        String token = Base64.getEncoder().encodeToString(tokenRaw.getBytes(StandardCharsets.UTF_8));
        return ResponseEntity.ok(Map.of("accessToken", token, "tokenType", "Bearer", "expiresIn", expiresIn));
    }

    public ResponseEntity<?> me(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("code", "UNAUTHORIZED"));
        }

        try {
            String token = authHeader.substring("Bearer ".length());
            String decoded = new String(Base64.getDecoder().decode(token), StandardCharsets.UTF_8);
            String[] parts = decoded.split(":", 3);
            if (parts.length < 2) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("code", "UNAUTHORIZED"));
            }
            return ResponseEntity.ok(Map.of("id", Long.parseLong(parts[0]), "email", parts[1]));
        } catch (Exception ignored) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("code", "UNAUTHORIZED"));
        }
    }

    private boolean invalidEmail(String email) {
        return email == null || !email.contains("@") || email.startsWith("@") || email.endsWith("@");
    }
}
