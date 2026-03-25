package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.dto.promotion.CreatePromotionRequest;
import starter.model.Promotion;
import starter.repository.PromotionRepository;

import java.util.Map;

@Service
public class PromotionService {
    private final PromotionRepository promotionRepository;

    public PromotionService(PromotionRepository promotionRepository) {
        this.promotionRepository = promotionRepository;
    }

    public ResponseEntity<?> create(CreatePromotionRequest request) {
        Promotion saved = promotionRepository.save(new Promotion(
                null,
                request.name(),
                request.discountPercent(),
                request.discountAmount(),
                request.startDate(),
                request.endDate()
        ));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("id", saved.id(), "name", saved.name()));
    }
}
