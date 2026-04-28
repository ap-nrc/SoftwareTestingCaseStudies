package main.java.SocialNetworkApp.services;

import main.java.SocialNetworkApp.domain.MemberRepository;

public final class LoginService {

    private static final String ADMIN = "ADMIN";

    public static LoginResult login(
            String input,
            MemberRepository repository
    ) {
        if (ADMIN.equals(input)) {
            return LoginResult.admin();
        }
        return repository.findByEmail(input)
                .map(LoginResult::member)
                .orElse(LoginResult.notFound());
    }
}