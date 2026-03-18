package com.apress.users;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class UsersHttpRequestTests {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void usersEndPointShouldReturnCollectionWithTwoUsers() {
        webTestClient.get().uri("/users")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(User.class)
                .value(users -> {
                    Assertions.assertThat(users.size()).isGreaterThanOrEqualTo(2);
                });
    }

    @Test
    void userEndPointPostNewUserShouldReturnOk() {
        User newUser = new User(null, "dummy@email.com", "Dummy", null, "aw2s0me", List.of("USER"), true);

        webTestClient.post().uri("/users")
                .body(Mono.just(newUser), User.class)
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    void userEndPointFindUserByEmailShouldReturnUser() {
        webTestClient.get().uri("/users/ximena@email.com")
                .exchange()
                .expectStatus().isOk()
                .expectBody(User.class)
                .value(user -> {
                    Assertions.assertThat(user).isNotNull();
                    Assertions.assertThat(user.getEmail()).isEqualTo("ximena@email.com");
                });
    }

    @Test
    void userEndPointDeleteUserShouldReturnNoContent() {
        webTestClient.delete().uri("/users/norma@email.com")
                .exchange()
                .expectStatus().isNoContent();
    }
}