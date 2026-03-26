package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.dto.member.MemberResponse;
import starter.dto.member.SignupRequest;
import starter.model.Member;
import starter.repository.MemberRepository;

import java.util.Map;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public ResponseEntity<?> signup(SignupRequest request) {
        if (memberRepository.existsByEmail(request.email().trim())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("code", "DUPLICATE_EMAIL", "message", "email already exists"));
        }
        Member saved = memberRepository.save(request.name().trim(), request.email().trim(), request.age());
        return ResponseEntity.status(HttpStatus.CREATED).body(MemberResponse.from(saved));
    }
}
