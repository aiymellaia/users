//package com.apress.users;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.reactive.function.server.RouterFunction;
//import org.springframework.web.reactive.function.server.ServerResponse;
//
//import static org.springframework.web.reactive.function.server.RequestPredicates.*;
//import static org.springframework.web.reactive.function.server.RouterFunctions.route;
//
//@Configuration
//public class UserRoutes {
//
//    @Bean
//    public RouterFunction<ServerResponse> usersRoute(UserRepository userRepository) {
//        return route(GET("/users"), request ->
//                ServerResponse.ok().body(userRepository.findAll(), User.class));
//    }
//
//    @Bean
//    public RouterFunction<ServerResponse> postUserRoute(UserRepository userRepository) {
//        return route(POST("/users"), request ->
//                request.bodyToMono(User.class)
//                        .flatMap(userRepository::save)
//                        .flatMap(saved -> ServerResponse
//                                .status(org.springframework.http.HttpStatus.CREATED) // Статус 201
//                                .bodyValue(saved)));
//    }
//
//    @Bean
//    public RouterFunction<ServerResponse> findUserByEmail(UserRepository userRepository) {
//        return route(GET("/users/{email}"), request ->
//                ServerResponse.ok().body(
//                        userRepository.findByEmail(request.pathVariable("email")),
//                        User.class));
//    }
//
//    @Bean
//    public RouterFunction<ServerResponse> deleteUserByEmail(UserRepository userRepository) {
//        return route(DELETE("/users/{email}"), request ->
//                userRepository.deleteByEmail(request.pathVariable("email"))
//                        .then(ServerResponse.noContent().build()));
//    }
//}