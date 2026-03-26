package starter.dto.member;

import starter.model.Member;

public record MemberResponse(Long id, String name, String email, int age) {
    public static MemberResponse from(Member member) {
        return new MemberResponse(member.id(), member.name(), member.email(), member.age());
    }
}
