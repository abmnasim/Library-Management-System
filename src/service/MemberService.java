package src.service;

import java.util.Comparator;
import java.util.List;

import src.exception.MemberNotFoundException;
import src.model.Member;
import src.model.StudentMember;
import src.model.TeacherMember;
import src.repository.MemberRepository;

public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public void addMember(Member member) {
        memberRepository.add(member);
        System.out.println("Member added successfully.");
    }

    public Member findMember(int id) throws MemberNotFoundException {
        return memberRepository.findById(id).orElseThrow(() -> new MemberNotFoundException("Member with ID " + id + " not found."));
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll().values().stream().sorted(Comparator.comparing(Member::getId)).toList();
    }

    public Member createMember(int id, String name, String email, String type) {
        if (type.equalsIgnoreCase("student")) {
            return new StudentMember(id, name, email);
        }

        if (type.equalsIgnoreCase("teacher")) {
            return new TeacherMember(id, name, email);
        }

        throw new IllegalArgumentException("Unknow member type.");
    }
}
