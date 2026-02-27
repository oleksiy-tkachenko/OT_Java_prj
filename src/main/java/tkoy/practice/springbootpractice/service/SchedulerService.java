package tkoy.practice.springbootpractice.service;

import jakarta.annotation.PostConstruct;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;
import tkoy.practice.springbootpractice.entity.CronJob;
import tkoy.practice.springbootpractice.entity.User;
import tkoy.practice.springbootpractice.enums.LogType;
import tkoy.practice.springbootpractice.repository.CronJobRepository;
import tkoy.practice.springbootpractice.repository.UserRepository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

@Service
public class SchedulerService {

    private final TaskScheduler taskScheduler;
    private final CronJobRepository cronJobRepository;
    private final UserService userService;
    private final EmailService emailService;

    private final Map<Long, ScheduledFuture<?>> runningTasks = new ConcurrentHashMap<>();

    public SchedulerService(
           TaskScheduler taskScheduler,
           CronJobRepository cronJobRepository,
           UserService userService,
           EmailService emailService
    ) {
        this.taskScheduler = taskScheduler;
        this.cronJobRepository = cronJobRepository;
        this.userService = userService;
        this.emailService = emailService;
    }

    public void scheduleJob(CronJob cronJob) {
        Runnable task = () -> {
            List<User> users = userService.getAllUsers();
            userService.getAllUsers().forEach(user ->
                emailService.sendEmail(user, LogType.CRON)
            );
        };

        ScheduledFuture<?> future = taskScheduler.schedule(
                task,
                new CronTrigger(cronJob.getExpression())
        );

        runningTasks.put(cronJob.getId(), future);
    }

    public void cancelJob(Long cronJobId) {
        ScheduledFuture<?> future = runningTasks.get(cronJobId);
        if (future != null) {
            future.cancel(false);
            runningTasks.remove(cronJobId);
        }
    }

    public void rescheduleJob(CronJob cronJob) {
        cancelJob(cronJob.getId());
        scheduleJob(cronJob);
    }

    @PostConstruct
    public void initScheduledJobs() {
        cronJobRepository.findAll().forEach(this::scheduleJob);
    }
}