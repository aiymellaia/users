package com.apress.users;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.Arrays;

@Configuration
public class UserConfiguration {

    @Bean
    @Profile("default") // Выполнится только если не выбран другой профиль (например, test)
    public CommandLineRunner init(UserRepository userRepository) {
        return args -> {
            // Создаем первого пользователя
            User ximena = User.builder()
                    .email("ximena@email.com")
                    .name("Ximena")
                    .gravatarUrl("https://www.gravatar.com/avatar/23bb62a7d0ca63c9a804908e57bf6bd4?d=wavatar")
                    .password("aw2s0me")
                    .userRole(new ArrayList<>(Arrays.asList(UserRole.USER)))
                    .active(true)
                    .build();

            // Создаем второго пользователя
            User norma = User.builder()
                    .email("norma@email.com")
                    .name("Norma")
                    .gravatarUrl("https://www.gravatar.com/avatar/f07f7e553264c9710105edebe6c465e7?d=wavatar")
                    .password("aw2s0me")
                    .userRole(new ArrayList<>(Arrays.asList(UserRole.USER, UserRole.ADMIN)))
                    .active(true)
                    .build();

            // Сохраняем в базу (в MVC это блокирующие вызовы)
            userRepository.save(ximena);
            userRepository.save(norma);

            System.out.println("Sample users initialized in the database.");
        };
    }
}