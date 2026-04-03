package com.apress.users;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("mockMvc") // Позволяет использовать настройки именно для этого теста
class UserMockMvcTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createUserTests() throws Exception {
        // 1. Создаем объект пользователя
        User user = User.builder()
                .email("dummy@email.com")
                .name("Dummy")
                .password("aw2s0meR!")
                .userRole(List.of(UserRole.USER))
                .active(true)
                .build();

        // 2. Делаем POST запрос и получаем Location из заголовка
        String location = mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andReturn().getResponse().getHeader("Location");

        // 3. Используем полученную ссылку (Location), чтобы проверить, что юзер реально создался
        mockMvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("dummy@email.com"))
                .andExpect(jsonPath("$.active").value(true));
    }

    @Test
    void allUsersTests() throws Exception {
        // Этот тест сработает, если в базе уже есть хотя бы один "Dummy"
        // (например, созданный в предыдущем методе или через CommandLineRunner)

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                // Проверяем, что в списке есть хотя бы один активный пользователь
                .andExpect(jsonPath("$..active").value(Matchers.hasItem(true)));
    }
}