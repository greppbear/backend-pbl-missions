package starter;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import starter.dto.auth.LoginResponse;
import starter.dto.member.SignupRequest;

import java.util.Map;

@RestController
@RequestMapping("/users")
@Tag(name = "auth")
public class AuthController {
    @PostMapping("/signup")
    @Operation(summary = "회원가입")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("email", request.email()));
    }

    @PostMapping("/login")
    @Operation(summary = "로그인")
    public ResponseEntity<?> login(@RequestBody SignupRequest request) {
        return ResponseEntity.ok(LoginResponse.demo());
    }
}
