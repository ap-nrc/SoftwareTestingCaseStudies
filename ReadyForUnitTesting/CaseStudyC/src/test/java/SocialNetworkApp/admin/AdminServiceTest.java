package SocialNetworkApp.admin;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import SocialNetworkApp.domain.Member;
import SocialNetworkApp.domain.MemberRepository;

class AdminServiceTest {

    private MemberRepository repositoryWithMembers() {
        MemberRepository repo = new MemberRepository();
        repo.add(new Member("c@test.com","C","C","X", LocalDate.of(2000,1,1)));
        repo.add(new Member("a@test.com","A","A","X", LocalDate.of(2000,1,1)));
        repo.add(new Member("b@test.com","B","B","X", LocalDate.of(2000,1,1)));
        return repo;
    }

    @Test
    @DisplayName("B01 – All members are listed in alphabetical order by email")
    void whenListingMembers_thenMembersAreSortedAlphabetically() {
        List<Member> members =
                AdminService.listAllMembers(repositoryWithMembers());

        assertEquals("a@test.com", members.get(0).email());
        assertEquals("b@test.com", members.get(1).email());
        assertEquals("c@test.com", members.get(2).email());
    }

    @Test
    @DisplayName("B02 – Removing a non-existent email results in a warning")
    void whenRemovingNonExistentEmail_thenWarningIsReturned() {
        MemberRepository repo = repositoryWithMembers();

        AdminActionResult result =
                AdminService.removeMember(repo, "missing@test.com", 'Y');

        assertEquals(AdminActionResult.Type.MEMBER_NOT_FOUND, result.type());
        assertEquals(3, repo.count());
    }

    @Test
    @DisplayName("B03 – Member is not removed when admin does not confirm")
    void whenAdminDoesNotConfirmRemoval_thenMemberIsNotRemoved() {
        MemberRepository repo = repositoryWithMembers();

        AdminActionResult result =
                AdminService.removeMember(repo, "a@test.com", 'N');

        assertEquals(AdminActionResult.Type.REMOVAL_CANCELLED, result.type());
        assertEquals(3, repo.count());
    }

    @Test
    @DisplayName("B04 – Member is removed only when admin confirms with Y or y")
    void whenAdminConfirmsRemoval_thenMemberIsRemoved() {
        MemberRepository repo = repositoryWithMembers();

        AdminActionResult result =
                AdminService.removeMember(repo, "a@test.com", 'y');

        assertEquals(AdminActionResult.Type.MEMBER_REMOVED, result.type());
        assertEquals(2, repo.count());
    }
}
