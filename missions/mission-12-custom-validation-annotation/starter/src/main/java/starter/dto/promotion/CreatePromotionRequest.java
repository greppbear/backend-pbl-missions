package starter.dto.promotion;

import java.time.LocalDate;

public record CreatePromotionRequest(
        String name,
        Integer discountPercent,
        Integer discountAmount,
        LocalDate startDate,
        LocalDate endDate
) {
}
