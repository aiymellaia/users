package com.apress.users;

import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import java.util.Set;

public class UserBuilder {
    private User user;
    private Validator validator;

    private UserBuilder(User user, Validator validator) {
        this.user = user;
        this.validator = validator;
    }

    public static UserBuilder createUser(Validator v) {
        return new UserBuilder(new User(), v);
    }

    // Если валидатор не нужен
    public static UserBuilder createUser() {
        return new UserBuilder(new User(), null);
    }

    public UserBuilder withEmail(String email) {
        user.setEmail(email);
        return this;
    }

    public UserBuilder withPassword(String password) {
        user.setPassword(password);
        return this;
    }

    public UserBuilder withName(String name) {
        user.setName(name);
        return this;
    }

    public UserBuilder withRoles(UserRole... roles) {
        user.setUserRoleArr(roles);
        return this;
    }

    public UserBuilder active() {
        user.setActive(true);
        return this;
    }

    public UserBuilder inactive() {
        user.setActive(false);
        return this;
    }

    public User build() {
        // Проверка валидации (как в книге)
        if (validator != null) {
            var violations = validator.validate(user);
            if (!violations.isEmpty()) {
                throw new ConstraintViolationException(violations);
            }
        }

        // Генерация аватарки (нужен класс UserGravatar, про который шла речь в книге)
        if (user.getEmail() != null) {
            user.setGravatarUrl(UserGravatar.getGravatarUrlFromEmail(user.getEmail()));
        }

        return user;
    }
}