package tkoy.practice.springbootpractice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tkoy.practice.springbootpractice.entity.User;
import tkoy.practice.springbootpractice.enums.LogType;
import tkoy.practice.springbootpractice.service.EmailService;
import tkoy.practice.springbootpractice.service.UserService;

@RestController
@RequestMapping("/api/v1/email")
public class EmailController {

    private final EmailService emailService;
    private final UserService userService;

    public EmailController(
            EmailService emailService,
            UserService userService
    ) {
        this.emailService = emailService;
        this.userService = userService;
    }

    @PostMapping("/send/{userId}")
    public ResponseEntity<Void> sendEmail(@PathVariable Long userId) {
        User user = userService.getUserById(userId);
        emailService.sendEmail(user, LogType.REST);
        return ResponseEntity.ok().build();
    }
}
