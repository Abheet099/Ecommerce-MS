package com.ecommerce.identity.infrastructure.persistence;

import com.ecommerce.identity.application.port.UserAccountRepository;
import com.ecommerce.identity.domain.model.Role;
import com.ecommerce.identity.domain.model.UserAccount;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
public class JpaUserAccountRepository implements UserAccountRepository {

    private final SpringDataUserAccountJpaRepository jpaRepository;

    public JpaUserAccountRepository(SpringDataUserAccountJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<UserAccount> findByEmail(String email) {
        return jpaRepository.findByEmail(email).map(this::toDomain);
    }

    @Override
    public boolean saveIfAbsent(UserAccount userAccount) {
        try {
            jpaRepository.saveAndFlush(toEntity(userAccount));
            return true;
        } catch (DataIntegrityViolationException exception) {
            return false;
        }
    }

    private UserAccountEntity toEntity(UserAccount userAccount) {
        return new UserAccountEntity(
                userAccount.id(),
                userAccount.email(),
                userAccount.passwordHash(),
                serializeRoles(userAccount.roles()),
                userAccount.createdAt()
        );
    }

    private UserAccount toDomain(UserAccountEntity entity) {
        return new UserAccount(
                entity.getId(),
                entity.getEmail(),
                entity.getPasswordHash(),
                deserializeRoles(entity.getRoles()),
                entity.getCreatedAt()
        );
    }

    private String serializeRoles(Set<Role> roles) {
        return roles.stream()
                .map(Role::name)
                .sorted()
                .collect(Collectors.joining(","));
    }

    private Set<Role> deserializeRoles(String roles) {
        return Arrays.stream(roles.split(","))
                .map(Role::valueOf)
                .collect(Collectors.toUnmodifiableSet());
    }
}

