package starter.dto.promotion;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record CreatePromotionRequest(
        @NotBlank(message = "name must not be blank")
        String name,
        Integer discountPercent,
        Integer discountAmount,
        LocalDate startDate,
        LocalDate endDate
) {
}
