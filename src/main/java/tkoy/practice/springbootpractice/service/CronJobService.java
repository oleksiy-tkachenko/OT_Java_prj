package tkoy.practice.springbootpractice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tkoy.practice.springbootpractice.entity.CronJob;
import tkoy.practice.springbootpractice.exception.CronNotFoundException;
import tkoy.practice.springbootpractice.repository.CronJobRepository;

@Service
public class CronJobService {

    private final CronJobRepository cronJobRepository;
    private final SchedulerService schedulerService;

    public CronJobService(
            CronJobRepository cronJobRepository,
            SchedulerService schedulerService
    ) {
        this.cronJobRepository = cronJobRepository;
        this.schedulerService = schedulerService;
    }

    public CronJob createCronJob(CronJob cronJob) {
        CronJob saved = cronJobRepository.save(cronJob);
        schedulerService.scheduleJob(saved);
        return saved;
    }

    public CronJob updateCronJob(Long id, CronJob updatedCronJob) {
        CronJob existing = cronJobRepository.findById(id)
                .orElseThrow(() -> new CronNotFoundException(id));
        existing.setExpression(updatedCronJob.getExpression());
        cronJobRepository.save(existing);
        schedulerService.rescheduleJob(existing);
        return existing;
    }

    public void deleteCronJob(Long id) {
        CronJob existing = cronJobRepository.findById(id)
                .orElseThrow(() -> new CronNotFoundException(id));
        cronJobRepository.delete(existing);
        schedulerService.cancelJob(existing.getId());
    }

    public Page<CronJob> getCronJobs(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return cronJobRepository.findAllByOrderByCreatedOnDesc(pageable);
    }
}