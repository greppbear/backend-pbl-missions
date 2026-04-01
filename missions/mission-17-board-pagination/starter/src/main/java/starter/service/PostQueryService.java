package starter.service;

import lombok.RequiredArgsConstructor;
import starter.repository.PostQueryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PostQueryService {
    @SuppressWarnings("unused")
    private final PostQueryRepository postQueryRepository;

    public ResponseEntity<?> list(int page, int size, String sort) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of(
                "code", "NOT_IMPLEMENTED",
                "message", "TODO: 정렬/페이징 조회와 페이지 응답 생성을 구현하세요."
        ));
    }
}
