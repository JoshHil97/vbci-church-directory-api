package com.joshuahilarion.church_directory_api;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@CrossOrigin(origins = "*") // allow frontend access later
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // CREATE a member
    @PostMapping
    public Member createMember(@RequestBody @Valid Member member) {
        return memberService.createMember(member);
    }

    // GET all members
    @GetMapping
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    // GET one member by ID
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id);
    }

    // FILTER: GET members by ministry
    // Example: GET /api/members/by-ministry?ministry=Worship
    @GetMapping("/by-ministry")
    public List<Member> getMembersByMinistry(@RequestParam String ministry) {
        return memberService.getMembersByMinistry(ministry);
    }

    // SEARCH: GET members where name contains text
    // Example: GET /api/members/search?name=josh
    @GetMapping("/search")
    public List<Member> searchMembersByName(@RequestParam("name") String namePart) {
        return memberService.searchMembersByName(namePart);
    }

    // UPDATE a member
    @PutMapping("/{id}")
    public Member updateMember(
            @PathVariable Long id,
            @RequestBody @Valid Member member
    ) {
        return memberService.updateMember(id, member);
    }

    // DELETE a member
    @DeleteMapping("/{id}")
    public void deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
    }
}
