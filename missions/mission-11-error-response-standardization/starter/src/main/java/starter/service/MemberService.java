package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.dto.common.ErrorResponse;
import starter.dto.member.SignupRequest;
import starter.repository.MemberRepository;

import java.time.Instant;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public ResponseEntity<?> signup(SignupRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(new ErrorResponse("NOT_IMPLEMENTED", "TODO: 표준 에러 응답과 회원가입 로직을 구현하세요.", Instant.now(), null));
    }
}
