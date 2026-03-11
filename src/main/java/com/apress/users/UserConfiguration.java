package com.apress.users;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertCallback;

import java.util.List;

@Configuration
public class UserConfiguration implements BeforeConvertCallback<User> {

    @Bean
    public ApplicationListener<ApplicationReadyEvent> init(UserRepository userRepository) {
        return event -> {
            userRepository.save(new User("ximena@email.com", "Ximena", null, "aw2s0meR!", List.of(UserRole.USER), true));
            userRepository.save(new User("norma@email.com", "Norma", null, "aw2s0meR!", List.of(UserRole.USER, UserRole.ADMIN), true));
        };
    }

    @Override
    public User onBeforeConvert(User entity, String collection) {
        if (entity.getGravatarUrl() == null) {
            entity.setGravatarUrl(UserGravatar.getGravatarUrlFromEmail(entity.getEmail()));
        }
        if (entity.getUserRole() == null) {
            entity.setUserRole(List.of(UserRole.INFO));
        }
        return entity;
    }
}