package tkoy.practice.springbootpractice.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tkoy.practice.springbootpractice.entity.User;
import tkoy.practice.springbootpractice.service.UserService;
import tkoy.practice.springbootpractice.util.PaginationValidation;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public Page <User> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int pageSize
    ) {
        PaginationValidation.validate(page, pageSize);
        return userService.getUsers(page, pageSize);
    }

    @GetMapping("/search")
    public User searchUser(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String email
    ) {
        if ((username == null || username.isBlank()) &&
                (email == null || email.isBlank())) {
            throw new IllegalArgumentException("Username or email must be provided");
        }
        return userService.searchUser(username, email);
    }

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        User createdUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Long id,
            @Valid @RequestBody User updatedUser
    ) {
        return userService.updateUser(id, updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
