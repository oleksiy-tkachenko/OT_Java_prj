package tkoy.practice.springbootpractice.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import tkoy.practice.springbootpractice.entity.User;
import tkoy.practice.springbootpractice.enums.LogType;

@Service
public class EmailService {

    private final JavaMailSender mailSender;
    private final MailLogService mailLogService;

    public EmailService(
            JavaMailSender mailSender,
            MailLogService mailLogService
    ) {
        this.mailSender = mailSender;
        this.mailLogService = mailLogService;
    }

    public void sendEmail(User user, LogType type) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Вітання!");
        message.setText(
                "Ім'я користувача: " + user.getUsername() + "\n" +
                "Дата та час створення: " + user.getCreatedOn()
        );
        mailSender.send(message);
        mailLogService.log(user, type);
    }
}