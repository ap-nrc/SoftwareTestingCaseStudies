package main.java.SocialNetworkApp.admin;

import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;

import java.util.List;

public final class AdminService {

    public static List<Member> listAllMembers(MemberRepository repository) {
        return repository.allSortedByEmail();
    }

    public static AdminActionResult removeMember(
            MemberRepository repository,
            String email,
            char confirmation
    ) {
        if (!repository.contains(email)) {
            return AdminActionResult.memberNotFound();
        }

        if (confirmation != 'Y' && confirmation != 'y') {
            return AdminActionResult.removalCancelled();
        }

        repository.removeByEmail(email);
        return AdminActionResult.memberRemoved();
    }
}
