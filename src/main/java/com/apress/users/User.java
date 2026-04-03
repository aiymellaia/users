package com.apress.users;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Table(name = "PEOPLE")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true) // Позволяет создавать билдер из существующего объекта
public class User {

        @Id
        @NotBlank(message = "Email can not be empty")
        private String email;

        @NotBlank(message = "Name can not be empty")
        private String name;

        private String gravatarUrl;

        @NotBlank(message = "Password can not be empty")
        private String password;

        @ElementCollection(fetch = FetchType.EAGER)
        @Enumerated(EnumType.STRING)
        private Collection<UserRole> userRole = new ArrayList<>();

        private boolean active = false;

        public void setUserRoleArr(UserRole... roles) {
                this.userRole = new ArrayList<>(java.util.Arrays.asList(roles));
        }
}