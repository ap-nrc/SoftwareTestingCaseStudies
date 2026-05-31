package SocialNetworkApp.data;

import java.time.LocalDate;

import SocialNetworkApp.domain.Member;
import SocialNetworkApp.domain.MemberRepository;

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