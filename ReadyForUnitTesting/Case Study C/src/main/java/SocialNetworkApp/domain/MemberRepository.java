package main.java.SocialNetworkApp.domain;

import java.util.*;

public class MemberRepository {

    private final Map<String, Member> membersByEmail = new TreeMap<>();

    public boolean contains(String email) {
        return membersByEmail.containsKey(email);
    }

    public void add(Member member) {
        membersByEmail.put(member.email(), member);
    }

    public Optional<Member> findByEmail(String email) {
        return Optional.ofNullable(membersByEmail.get(email));
    }

    public int count() {
        return membersByEmail.size();
    }

    public Collection<Member> all() {
        return membersByEmail.values();
    }

    public boolean removeByEmail(String email) {
        return membersByEmail.remove(email) != null;
    }

    public List<Member> allSortedByEmail() {
        return new ArrayList<>(membersByEmail.values());
    }

//    public List<Member> all() {
//        return new ArrayList<>(membersByEmail.values());
//    }

    public void remove(Member member) {
        membersByEmail.remove(member.email());
    }

    public void reindex() {
        Map<String, Member> rebuilt = new TreeMap<>();
        for (Member member : membersByEmail.values()) {
            rebuilt.put(member.email(), member);
        }
        membersByEmail.clear();
        membersByEmail.putAll(rebuilt);
    }

}