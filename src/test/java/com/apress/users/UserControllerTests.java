package com.apress.users;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UsersController.class)
public class UserControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserRepository userRepository;

    @Test
    public void allUsersTest() throws Exception {
        Mockito.when(userRepository.findAll()).thenReturn(
                Arrays.asList(
                        UserBuilder.createUser()
                                .withName("Ximena")
                                .withEmail("ximena@email.com")
                                .active()
                                .withRoles(UserRole.USER, UserRole.ADMIN)
                                .withPassword("aw3s0m3R!")
                                .build(),
                        UserBuilder.createUser()
                                .withName("Norma")
                                .withEmail("norma@email.com")
                                .active()
                                .withRoles(UserRole.USER)
                                .withPassword("aw3s0m3R!")
                                .build()
                )
        );

        mockMvc.perform(get("/users"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].active").value(true));
    }

    @Test
    public void newUserTest() throws Exception {
        User user = UserBuilder.createUser()
                .withName("Dummy")
                .withEmail("dummy@email.com")
                .active()
                .withRoles(UserRole.USER, UserRole.ADMIN)
                .withPassword("aw3s0m3R!")
                .build();

        Mockito.when(userRepository.save(any(User.class))).thenReturn(user);

        mockMvc.perform(
                        post("/users")
                                .content(toJson(user))
                                .contentType(MediaType.APPLICATION_JSON)
                )
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("dummy@email.com"));
    }

    @Test
    public void findUserByEmailTest() throws Exception {
        User user = UserBuilder.createUser()
                .withName("Dummy")
                .withEmail("dummy@email.com")
                .active()
                .withRoles(UserRole.USER, UserRole.ADMIN)
                .withPassword("aw3s0m3R!")
                .build();

        Mockito.when(userRepository.findById(user.getEmail())).thenReturn(Optional.of(user));

        mockMvc.perform(get("/users/{email}", user.getEmail())
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("dummy@email.com"));
    }

    @Test
    public void deleteUserByEmailTest() throws Exception {
        String email = "dummy@email.com";

        Mockito.doNothing().when(userRepository).deleteById(email);

        mockMvc.perform(delete("/users/{email}", email))
                .andExpect(status().isNoContent());
    }

    private String toJson(Object obj) throws Exception {
        return new ObjectMapper().writeValueAsString(obj);
    }
}