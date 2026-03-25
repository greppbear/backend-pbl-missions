package starter.model;

import java.time.LocalDate;

public record Promotion(Long id, String name, Integer discountPercent, Integer discountAmount, LocalDate startDate, LocalDate endDate) {
}
