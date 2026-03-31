package starter.dto.auth;

import java.util.UUID;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {
    public static LoginResponse demo() {
        return new LoginResponse(UUID.randomUUID().toString(), "Bearer", 3600L);
    }
}
