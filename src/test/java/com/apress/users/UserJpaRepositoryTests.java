package com.apress.users;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(UserConfiguration.class)
@org.springframework.boot.test.autoconfigure.properties.PropertyMapping("spring.sql.init.mode=never")
public class UserJpaRepositoryTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    void findAllTest() {
        userRepository.save(UserBuilder.createUser()
                .withName("Test")
                .withEmail("test@mail.com")
                .withPassword("p@ssword123") // <--- Вот это исправит ошибку
                .active()
                .build());

        Iterable<User> expectedUsers = userRepository.findAll();
        assertThat(expectedUsers).isNotEmpty();
        assertThat(expectedUsers.iterator().next()).isInstanceOf(User.class);
    }
    @Test
    void saveTest() {
        User dummyUser = UserBuilder.createUser()
                .withName("Dummy")
                .withEmail("dummy@email.com")
                .active()
                .withRoles(UserRole.INFO)
                .withPassword("aw3s0m3R!")
                .build();

        User savedUser = userRepository.save(dummyUser);

        assertThat(savedUser).isNotNull();
        assertThat(savedUser.getEmail()).isEqualTo("dummy@email.com");
        assertThat(savedUser.isActive()).isTrue();
    }

    @Test
    void findByIdTest() {
        // Сначала создаем юзера, которого будем искать
        User norma = UserBuilder.createUser().withName("Norma").withEmail("norma@email.com").build();
        userRepository.save(norma);

        Optional<User> expectedUser = userRepository.findById("norma@email.com");

        assertThat(expectedUser).isPresent();
        assertThat(expectedUser.get().getName()).isEqualTo("Norma");
    }

    @Test
    void deleteByIdTest() {
        String email = "ximena@email.com";
        // Сначала создаем юзера для удаления
        User ximena = UserBuilder.createUser().withEmail(email).build();
        userRepository.save(ximena);

        // Проверяем, что он есть
        assertThat(userRepository.findById(email)).isPresent();

        // Удаляем
        userRepository.deleteById(email);

        // Проверяем, что пусто
        assertThat(userRepository.findById(email)).isEmpty();
    }
}