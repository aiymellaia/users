//package com.apress.users;
//
//import org.assertj.core.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.web.client.TestRestTemplate;
//import org.springframework.boot.test.web.server.LocalServerPort;
//
//import java.util.Collection;
//
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//class UsersApplicationTests {
//
//	@LocalServerPort
//	private int port;
//
//	private final String BASE_URL = "http://localhost:";
//	private final String USERS_PATH = "/users";
//
//	@Autowired
//	private TestRestTemplate restTemplate;
//
//	@Test
//	void usersEndPointShouldReturnCollection() {
//		Collection response = restTemplate.getForObject(
//				BASE_URL + port + USERS_PATH,
//				Collection.class
//		);
//
//		Assertions.assertThat(response).isNotEmpty();
//	}
//
//	@Test
//	void userEndPointPostNewUserShouldReturnUser() {
//		User user = User.builder()
//				.email("dummy@email.com")
//				.name("Dummy")
//				.password("aw2s0meR!")
//				.active(true)
//				.build();
//
//		User response = restTemplate.postForObject(
//				BASE_URL + port + USERS_PATH,
//				user,
//				User.class
//		);
//
//		Assertions.assertThat(response).isNotNull();
//		Assertions.assertThat(response.getEmail()).isEqualTo(user.getEmail());
//	}
//
//	@Test
//	void userEndPointFindUserShouldReturnUser() {
//		String email = "ximena@email.com";
//		User user = restTemplate.getForObject(BASE_URL + port + USERS_PATH + "/1", User.class);
//
//		Assertions.assertThat(user).isNotNull();
//		Assertions.assertThat(user.getEmail()).isEqualTo(email);
//	}
//
//	@Test
//	void userEndPointDeleteUserShouldWork() {
//		User[] usersBefore = restTemplate.getForObject(BASE_URL + port + USERS_PATH, User[].class);
//		int initialSize = usersBefore.length;
//
//		restTemplate.delete(BASE_URL + port + USERS_PATH + "/1");
//
//		User[] usersAfter = restTemplate.getForObject(BASE_URL + port + USERS_PATH, User[].class);
//
//		Assertions.assertThat(usersAfter.length).isEqualTo(initialSize - 1);
//	}
//}