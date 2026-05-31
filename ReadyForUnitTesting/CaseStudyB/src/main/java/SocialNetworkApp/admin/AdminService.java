package SocialNetworkApp.admin;

import java.util.List;

import SocialNetworkApp.domain.Member;
import SocialNetworkApp.domain.MemberRepository;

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
