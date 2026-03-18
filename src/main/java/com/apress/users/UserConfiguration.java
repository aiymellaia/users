package com.apress.users;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.mapping.event.BeforeConvertCallback;
import org.springframework.data.relational.core.sql.SqlIdentifier;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

@Configuration
public class UserConfiguration {

    @Component
    public static class GravatarUrlGeneratingCallback implements BeforeConvertCallback<User> {
        @Override
        public Mono<User> onBeforeConvert(User user, SqlIdentifier table) {
            if (user.getId() == null && (user.getGravatarUrl() == null || user.getGravatarUrl().isEmpty())) {
                return Mono.just(user.withGravatarUrl(UserGravatar.getGravatarUrlFromEmail(user.getEmail())));
            }
            return Mono.just(user);
        }
    }

    @Bean
    public CommandLineRunner init(UserRepository userRepository) {
        return args -> {
            userRepository.saveAll(List.of(
                    new User(null, "ximena@email.com", "Ximena", null, "aw2s0me", List.of("USER"), true),
                    new User(null, "norma@email.com", "Norma", null, "aw2s0me", List.of("USER", "ADMIN"), true)
            )).blockLast(Duration.ofSeconds(10));
        };
    }
}