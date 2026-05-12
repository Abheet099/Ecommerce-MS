package com.ecommerce.identity.application.port;

import com.ecommerce.identity.domain.model.UserAccount;

import java.util.Optional;

public interface UserAccountRepository {

    Optional<UserAccount> findByEmail(String email);

    boolean saveIfAbsent(UserAccount userAccount);
}

