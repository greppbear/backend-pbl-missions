package starter.service;

import starter.repository.PostQueryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PostQueryService {
    @SuppressWarnings("unused")
    private final PostQueryRepository postQueryRepository;

    public PostQueryService(PostQueryRepository postQueryRepository) {
        this.postQueryRepository = postQueryRepository;
    }

    public ResponseEntity<?> list(int page, int size, String sort) {
        if (page < 0 || size < 1 || size > 50) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "message", "invalid page/size"));
        }
        if (!"createdAt,desc".equals(sort) && !"createdAt,asc".equals(sort)) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "message", "invalid sort"));
        }
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of(
                "code", "NOT_IMPLEMENTED",
                "message", "TODO: 정렬/페이징 조회와 페이지 응답 생성을 구현하세요."
        ));
    }
}
