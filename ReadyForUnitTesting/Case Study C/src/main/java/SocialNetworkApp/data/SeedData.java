package main.java.SocialNetworkApp.data;

import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;

import java.time.LocalDate;

import static test.java.SocialNetworkApp.member.MemberActionsTest.linkFriends;

public final class SeedData {

    public static MemberRepository initialMembers() {
        MemberRepository repo = new MemberRepository();

        Member john = new Member(
                "j.smith@hotmail.com", "John", "Smith",
                "Coleraine", LocalDate.of(2001, 10, 30));

        Member anna = new Member(
                "a.jones@hotmail.com", "Anna", "Jones",
                "Coleraine", LocalDate.of(2000, 4, 25));

        Member mary = new Member(
                "m.yaris@gmail.com", "Mary", "Yaris",
                "Coleraine", LocalDate.of(2003, 5, 6));

        Member james = new Member(
                "j.agnew@hotmail.com", "James", "Agnew",
                "Coleraine", LocalDate.of(2000, 9, 15));

        Member ciara = new Member(
                "c.robinson@gmail.com", "Ciara", "Robinson",
                "Portstewart", LocalDate.of(2002, 1, 1));

        Member bronagh = new Member(
                "b.jones@gmail.com", "Bronagh", "Jones",
                "Portstewart", LocalDate.of(2002, 12, 21));

        repo.add(john);
        repo.add(anna);
        repo.add(mary);
        repo.add(james);
        repo.add(ciara);
        repo.add(bronagh);

        linkFriends(john, anna);
        linkFriends(john, mary);
        linkFriends(anna, mary);
        linkFriends(anna, james);
        linkFriends(anna, bronagh);


        return repo;
    }
}