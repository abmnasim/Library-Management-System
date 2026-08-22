package src.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import src.model.Member;

public class MemberRepository {
    private final Map<Integer, Member> members;

    public MemberRepository() {
        members = new HashMap<>();
    }

    public MemberRepository(Map<Integer, Member> members) {
        this.members = members;
    }

    public void add(Member member) {
        members.put(member.getId(), member);
    }

    public void remove(int id) {
        members.remove(id);
    }

    public Optional<Member> findById(int id) {
        return Optional.ofNullable(members.get(id));
    }

    public Map<Integer, Member> findAll() {
        return new HashMap<>(members);
    }

    public long count() {
        return members.size();
    }
}
