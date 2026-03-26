package starter.dto.member;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record SignupRequest(
        @NotBlank(message = "name must not be blank")
        String name,
        @NotBlank(message = "email must not be blank")
        @Email(message = "email must be valid")
        String email,
        @Min(value = 14, message = "age must be at least 14")
        @Max(value = 120, message = "age must be at most 120")
        int age
) {
}
