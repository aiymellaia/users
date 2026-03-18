//package com.apress.users;
//
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
//
//import java.net.URI;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@RestController
//@RequestMapping("/users")
//public class UsersController {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    // Получить всех пользователей
//    @GetMapping
//    public ResponseEntity<Iterable<User>> getAll() {
//        return ResponseEntity.ok(userRepository.findAll());
//    }
//
//    // Получить одного по Email (ID в нашем случае)
//    @GetMapping("/{email}")
//    public ResponseEntity<User> findUserByEmail(@PathVariable String email) {
//        return ResponseEntity.of(userRepository.findById(email));
//    }
//
//    // Создать или обновить пользователя
//    @RequestMapping(method = {RequestMethod.POST, RequestMethod.PUT})
//    public ResponseEntity<User> save(@Valid @RequestBody User user) {
//        User saved = userRepository.save(user);
//
//        URI location = ServletUriComponentsBuilder
//                .fromCurrentRequest()
//                .path("/{email}")
//                .buildAndExpand(saved.getEmail())
//                .toUri();
//
//        return ResponseEntity.created(location).body(saved);
//    }
//
//    // Удалить пользователя
//    @DeleteMapping("/{email}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    public void delete(@PathVariable String email) {
//        userRepository.deleteById(email);
//    }
//}