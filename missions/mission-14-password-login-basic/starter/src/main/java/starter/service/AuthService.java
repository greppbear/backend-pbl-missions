package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import starter.dto.auth.LoginRequest;
import starter.dto.auth.SignupRequest;
import starter.entity.AppUser;
import starter.repository.AppUserRepository;

import java.util.Map;

@Service
public class AuthService {
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public ResponseEntity<?> signup(SignupRequest request) {
        if (appUserRepository.existsByEmail(request.email().trim())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("code", "DUPLICATE_EMAIL"));
        }
        AppUser saved = appUserRepository.save(new AppUser(request.email().trim(), request.password()));
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", saved.getId(), "email", saved.getEmail()));
    }

    public ResponseEntity<?> login(LoginRequest request) {
        AppUser user = appUserRepository.findByEmail(request.email().trim())
                .orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("code", "UNAUTHORIZED"));
        }
        if (!user.getPassword().equals(request.password())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("code", "UNAUTHORIZED"));
        }
        return ResponseEntity.ok(Map.of("id", user.getId(), "email", user.getEmail(), "authenticated", true));
    }
}
