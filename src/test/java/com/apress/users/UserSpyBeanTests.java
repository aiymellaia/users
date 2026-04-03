package com.apress.users;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("spyBean")
class UserSpyBeanTests {

    @Autowired
    private MockMvc mockMvc;

    @SpyBean
    private UserRepository userRepository; // "Шпионим" за реальным репозиторием

    @Test
    void testGetAllUsers() throws Exception {
        // 1. Создаем список пользователей, который хотим подкинуть
        List<User> mockUsers = Arrays.asList(
                UserBuilder.createUser()
                        .withName("Ximena")
                        .withEmail("ximena@email.com")
                        .build(),
                UserBuilder.createUser()
                        .withName("Norma")
                        .withEmail("norma@email.com")
                        .build()
        );

        // 2. Настраиваем шпиона: когда вызовут findAll, не иди в базу, а верни наш список
        doReturn(mockUsers).when(userRepository).findAll();

        // 3. Выполняем GET запрос
        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Ximena"))
                .andExpect(jsonPath("$[1].name").value("Norma"));

        // 4. Проверяем, что вызов реально дошел до репозитория
        verify(userRepository).findAll();
    }
}