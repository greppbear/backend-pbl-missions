package starter.service;

import starter.dto.common.ErrorResponse;
import starter.dto.member.MemberResponse;
import starter.dto.member.SignupRequest;
import starter.exception.DuplicateEmailException;
import starter.model.Member;
import starter.repository.MemberRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public ResponseEntity<?> signup(SignupRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.name().trim().length() > 20) {
            return badRequest("name is invalid");
        }
        if (request.email() == null || !request.email().contains("@")) {
            return badRequest("email is invalid");
        }
        if (request.age() < 14 || request.age() > 120) {
            return badRequest("age is invalid");
        }

        if (memberRepository.existsByEmail(request.email().trim())) {
            throw new DuplicateEmailException();
        }

        Member saved = memberRepository.save(request.name().trim(), request.email().trim(), request.age());
        return ResponseEntity.status(HttpStatus.CREATED).body(MemberResponse.from(saved));
    }

    public ResponseEntity<?> get(Long id) {
        Member member = memberRepository.findById(id);
        if (member == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("MEMBER_NOT_FOUND", "member not found", Instant.now()));
        }
        return ResponseEntity.ok(MemberResponse.from(member));
    }

    private ResponseEntity<ErrorResponse> badRequest(String message) {
        return ResponseEntity.badRequest().body(new ErrorResponse("BAD_REQUEST", message, Instant.now()));
    }
}
