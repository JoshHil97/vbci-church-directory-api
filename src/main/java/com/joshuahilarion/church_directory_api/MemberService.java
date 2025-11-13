package com.joshuahilarion.church_directory_api;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    // Spring injects the repository here
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // CREATE a new member
    public Member createMember(Member member) {
        return memberRepository.save(member);
    }

    // READ: get all members
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // READ: get one member by id
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
    }

    // READ: filter by ministry
    public List<Member> getMembersByMinistry(String ministry) {
        return memberRepository.findByMinistryIgnoreCase(ministry);
    }

    // READ: search by part of full name
    public List<Member> searchMembersByName(String namePart) {
        return memberRepository.findByFullNameContainingIgnoreCase(namePart);
    }

    // UPDATE an existing member
    public Member updateMember(Long id, Member updated) {
        Member existing = getMemberById(id); // throws if not found

        existing.setFullName(updated.getFullName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setMinistry(updated.getMinistry());

        return memberRepository.save(existing);
    }

    // DELETE a member
    public void deleteMember(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new MemberNotFoundException(id);
        }
        memberRepository.deleteById(id);
    }
}
