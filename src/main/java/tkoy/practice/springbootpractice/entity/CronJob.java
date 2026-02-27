package tkoy.practice.springbootpractice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table(name = "cron_jobs")
public class CronJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String expression;

    @Column(updatable = false)
    private LocalDateTime createdOn;

    protected CronJob() {}

    public CronJob(String expression) {
        this.expression = expression;
    }

    @PrePersist
    protected void onCreate() {
        this.createdOn = LocalDateTime.now();
    }

    public Long getId() {return id;}

    public String getExpression() {return expression;}
    public void setExpression(String expression) {this.expression = expression;}

    public LocalDateTime getCreatedOn() {return createdOn;}

}
