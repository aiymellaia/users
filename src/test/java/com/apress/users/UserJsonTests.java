package com.apress.users;

import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.json.JsonContent;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

@JsonTest
class UserJsonTests {

    @Autowired
    private JacksonTester<User> jacksonTester;

    @Test
    void serializeUserJsonTest() throws IOException {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

        User user = UserBuilder.createUser(validator)
                .withEmail("dummy@email.com")
                .withName("Dummy")
                .withPassword("aw2s0me")
                .withRoles(UserRole.USER)
                .active()
                .build();

        JsonContent<User> json = jacksonTester.write(user);

        assertThat(json).extractingJsonPathStringValue("$.email").isEqualTo("dummy@email.com");

        // Проверка массива ролей (в JSON это массив)
        assertThat(json).extractingJsonPathArrayValue("$.userRole").hasSize(1);

        assertThat(json).extractingJsonPathBooleanValue("$.active").isTrue();

        // Проверка, что аватарка сгенерировалась через Gravatar
        assertThat(json).extractingJsonPathStringValue("$.gravatarUrl").isNotNull();
    }

    @Test
    void userValidationTest() {
        // Проверяем, что если создать юзера без email, билд упадет (как в книге)
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

        assertThatExceptionOfType(ConstraintViolationException.class).isThrownBy(() -> {
            UserBuilder.createUser(validator)
                    .withName("Dummy") // email пропущен!
                    .withPassword("aw2s0me")
                    .build();
        });
    }

    @Test
    void deserializeUserJsonTest() throws IOException {
        String userJson = """
                {
                    "email": "dummy@email.com",
                    "name": "Dummy",
                    "password": "aw2s0me",
                    "userRole": ["USER"],
                    "active": true
                }
                """;

        User user = jacksonTester.parseObject(userJson);

        assertThat(user.getEmail()).isEqualTo("dummy@email.com");
        assertThat(user.getUserRole()).contains(UserRole.USER);
    }
}