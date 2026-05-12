package com.ecommerce.identity.infrastructure.persistence;

import com.ecommerce.identity.application.port.UserAccountRepository;
import com.ecommerce.identity.domain.model.UserAccount;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUserAccountRepository implements UserAccountRepository {

    private final Map<String, UserAccount> usersByEmail = new ConcurrentHashMap<>();

    @Override
    public Optional<UserAccount> findByEmail(String email) {
        return Optional.ofNullable(usersByEmail.get(email));
    }

    @Override
    public boolean saveIfAbsent(UserAccount userAccount) {
        return usersByEmail.putIfAbsent(userAccount.email(), userAccount) == null;
    }
}
