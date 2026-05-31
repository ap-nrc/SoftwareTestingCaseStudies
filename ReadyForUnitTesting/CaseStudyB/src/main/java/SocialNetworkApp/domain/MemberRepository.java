package SocialNetworkApp.domain;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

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

}