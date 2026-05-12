package com.ecommerce.identity.infrastructure.persistence;

import com.ecommerce.identity.domain.model.Role;
import com.ecommerce.identity.domain.model.UserAccount;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:identity;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
        "spring.flyway.enabled=true",
        "spring.jpa.hibernate.ddl-auto=validate"
})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(JpaUserAccountRepository.class)
class JpaUserAccountRepositoryTest {

    private final JpaUserAccountRepository repository;

    @Autowired
    JpaUserAccountRepositoryTest(JpaUserAccountRepository repository) {
        this.repository = repository;
    }

    @Test
    void savesAndLoadsUserAccount() {
        UserAccount user = new UserAccount(
                UUID.randomUUID(),
                "user@example.com",
                "password-hash",
                Set.of(Role.CUSTOMER),
                Instant.parse("2026-01-01T10:00:00Z")
        );

        boolean saved = repository.saveIfAbsent(user);

        assertThat(saved).isTrue();
        assertThat(repository.findByEmail("user@example.com")).contains(user);
    }

    @Test
    void rejectsDuplicateEmail() {
        UserAccount first = new UserAccount(
                UUID.randomUUID(),
                "user@example.com",
                "password-hash",
                Set.of(Role.CUSTOMER),
                Instant.parse("2026-01-01T10:00:00Z")
        );
        UserAccount duplicate = new UserAccount(
                UUID.randomUUID(),
                "user@example.com",
                "different-password-hash",
                Set.of(Role.CUSTOMER),
                Instant.parse("2026-01-01T10:01:00Z")
        );

        assertThat(repository.saveIfAbsent(first)).isTrue();
        assertThat(repository.saveIfAbsent(duplicate)).isFalse();
    }
}
