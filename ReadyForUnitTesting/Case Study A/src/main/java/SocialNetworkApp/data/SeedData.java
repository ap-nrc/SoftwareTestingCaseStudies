package main.java.SocialNetworkApp.data;

import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;

import java.time.LocalDate;

public final class SeedData {

    public static MemberRepository initialMembers() {
        MemberRepository repo = new MemberRepository();

        repo.add(new Member(
                "j.smith@hotmail.com",
                "John", "Smith", "Coleraine",
                LocalDate.of(2001, 10, 30)
        ));
        repo.add(new Member(
                "a.jones@hotmail.com",
                "Anna", "Jones", "Coleraine",
                LocalDate.of(2000, 4, 25)
        ));
        repo.add(new Member(
                "b.jones@gmail.com",
                "Bronagh", "Jones", "Portstewart",
                LocalDate.of(2002, 12, 21)
        ));

        return repo;
    }
}