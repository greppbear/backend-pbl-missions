package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.dto.promotion.CreatePromotionRequest;
import starter.repository.PromotionRepository;

import java.util.Map;

@Service
public class PromotionService {
    private final PromotionRepository promotionRepository;

    public PromotionService(PromotionRepository promotionRepository) {
        this.promotionRepository = promotionRepository;
    }

    public ResponseEntity<?> create(CreatePromotionRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(Map.of("code", "NOT_IMPLEMENTED", "message", "TODO: 커스텀 검증과 생성 흐름을 구현하세요."));
    }
}
