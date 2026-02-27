package tkoy.practice.springbootpractice.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.support.CronExpression;
import org.springframework.web.bind.annotation.*;
import tkoy.practice.springbootpractice.entity.CronJob;
import tkoy.practice.springbootpractice.service.CronJobService;
import tkoy.practice.springbootpractice.util.PaginationValidation;

@RestController
@RequestMapping("/api/v1/cron")
public class CronJobController {

    private final CronJobService cronJobService;

    public CronJobController(CronJobService cronJobService) {
        this.cronJobService = cronJobService;
    }

    @GetMapping
    public Page<CronJob> getCronJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int pageSize
    ) {
        PaginationValidation.validate(page, pageSize);
        return cronJobService.getCronJobs(page, pageSize);
    }

    @PostMapping
    public ResponseEntity<CronJob> createCronJob(@Valid @RequestBody CronJob cronJob) {
        if(!CronExpression.isValidExpression(cronJob.getExpression())){
            throw new IllegalArgumentException("Invalid cron expression: " + cronJob.getExpression());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(cronJobService.createCronJob(cronJob));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CronJob> updateCronJob(@PathVariable Long id, @Valid @RequestBody CronJob cronJob) {
        if(!CronExpression.isValidExpression(cronJob.getExpression())){
            throw new IllegalArgumentException("Invalid cron expression: " + cronJob.getExpression());
        }
        return ResponseEntity.ok(cronJobService.updateCronJob(id, cronJob));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCronJob(@PathVariable Long id) {
        cronJobService.deleteCronJob(id);
        return ResponseEntity.noContent().build();
    }
}
