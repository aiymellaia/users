package com.apress.users;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.Collection;
import java.util.UUID;

@Data
@Table("PEOPLE")
@AllArgsConstructor
@NoArgsConstructor
public class User {
        @Id
        private UUID id;

        @NotBlank(message = "Email cannot be empty")
        private String email;

        @NotBlank(message = "Name cannot be empty")
        private String name;

        private String gravatarUrl;

        @NotBlank(message = "Password cannot be empty")
        private String password;

        private Collection<String> userRole;

        private boolean active;

        public User withGravatarUrl(String url) {
                return new User(UUID.randomUUID(), this.email, this.name, url, this.password, this.userRole, this.active);
        }
}