package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.dto.member.SignupRequest;
import starter.repository.MemberRepository;

import java.util.Map;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public ResponseEntity<?> signup(SignupRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(Map.of("code", "NOT_IMPLEMENTED", "message", "TODO: 기본 검증과 회원가입 저장을 구현하세요."));
    }
}
