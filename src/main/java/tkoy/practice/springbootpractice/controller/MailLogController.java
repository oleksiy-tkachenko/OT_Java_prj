package tkoy.practice.springbootpractice.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tkoy.practice.springbootpractice.dto.UserStatsDto;
import tkoy.practice.springbootpractice.service.MailLogService;
import tkoy.practice.springbootpractice.util.PaginationValidation;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stats")
public class MailLogController {

    private final MailLogService mailLogService;

    public MailLogController(MailLogService mailLogService) {
        this.mailLogService = mailLogService;
    }

    @GetMapping
    public List<UserStatsDto> getUserStats(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int pageSize
    ) {
        PaginationValidation.validate(page, pageSize);
        return mailLogService.getUserStats(page, pageSize);
    }
}
