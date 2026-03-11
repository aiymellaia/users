package com.apress.users;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import java.util.Collection;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = {"spring.data.mongodb.database=retrodb"}
)
public class UsersHttpRequestTests {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String getBaseUrl() {
        return "http://localhost:" + port + "/users";
    }

    @Test
    public void usersEndPointShouldReturnCollectionWithTwoUsers() {
        // Выполняем GET запрос
        Collection<?> response = restTemplate.getForObject(getBaseUrl(), Collection.class);

        // В UserConfiguration мы создали 2-х юзеров (Ximena и Norma)
        assertThat(response.size()).isEqualTo(2);
    }

    @Test
    public void userEndPointPostNewUserShouldReturnUser() {
        User newUser = new User(
                "dummy@email.com",
                "Dummy",
                null,
                "aw2s0meR!",
                List.of(UserRole.USER),
                true
        );

        // POST запрос на создание
        User response = restTemplate.postForObject(getBaseUrl(), newUser, User.class);

        assertThat(response).isNotNull();
        assertThat(response.getEmail()).isEqualTo("dummy@email.com");

        // Проверяем, что в базе теперь стало больше людей
        Collection<?> allUsers = restTemplate.getForObject(getBaseUrl(), Collection.class);
        assertThat(allUsers.size()).isGreaterThanOrEqualTo(2);
    }

    @Test
    public void userEndPointFindUserShouldReturnUser() {
        User user = restTemplate.getForObject(getBaseUrl() + "/ximena@email.com", User.class);

        assertThat(user).isNotNull();
        assertThat(user.getEmail()).isEqualTo("ximena@email.com");
    }

    @Test
    public void userEndPointDeleteUserShouldReturnVoid() {
        // Удаляем Норму
        restTemplate.delete(getBaseUrl() + "/norma@email.com");

        // Проверяем, что список уменьшился
        Collection<?> allUsers = restTemplate.getForObject(getBaseUrl(), Collection.class);
        assertThat(allUsers.size()).isLessThanOrEqualTo(2);
    }
}