package starter;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@Tag(name = "me")
public class MeController {
    @GetMapping("/me")
    @Operation(summary = "내 정보 조회")
    public ResponseEntity<?> me() {
        return ResponseEntity.ok(Map.of("email", "me@test.com"));
    }
}
