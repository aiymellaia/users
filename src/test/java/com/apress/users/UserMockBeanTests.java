package com.apress.users;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("mockBean")
class UserMockBeanTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void saveUsers() throws Exception {
        // 1. Подготовка данных через наш Builder
        User user = UserBuilder.createUser()
                .withName("Dummy")
                .withEmail("dummy@email.com")
                .withPassword("aw3s0m3R!")
                .withRoles(UserRole.USER)
                .active()
                .build();

        // 2. Обучаем Mock: при любом сохранении возвращать нашего пользователя
        when(userRepository.save(ArgumentMatchers.any(User.class)))
                .thenReturn(user);

        // 3. Выполнение POST-запроса
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user))) // Превращаем объект в JSON
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value(user.getName()))
                .andExpect(jsonPath("$.email").value(user.getEmail()))
                .andExpect(jsonPath("$.userRole").isArray())
                .andExpect(jsonPath("$.userRole[0]").value("USER"));

        // 4. ВЕРИФИКАЦИЯ (Самое важное в этом тесте)
        // Проверяем, что метод save был вызван ровно 1 раз с объектом класса User
        verify(userRepository, times(1)).save(any(User.class));
    }
}