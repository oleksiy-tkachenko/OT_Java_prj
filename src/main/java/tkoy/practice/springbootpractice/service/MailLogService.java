package tkoy.practice.springbootpractice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tkoy.practice.springbootpractice.dto.UserStatsDto;
import tkoy.practice.springbootpractice.entity.MailLog;
import tkoy.practice.springbootpractice.entity.User;
import tkoy.practice.springbootpractice.enums.LogType;
import tkoy.practice.springbootpractice.repository.MailLogRepository;

import java.util.List;

@Service
public class MailLogService {

    private final MailLogRepository mailLogRepository;

    public MailLogService(MailLogRepository mailLogRepository) {
        this.mailLogRepository = mailLogRepository;
    }

    public List<UserStatsDto> getUserStats(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return mailLogRepository.findUserStats(pageable).getContent();
    }

    public void log(User user, LogType type) {
        mailLogRepository.save(new MailLog(user, type));
    }
}
