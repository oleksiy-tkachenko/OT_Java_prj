package tkoy.practice.springbootpractice.entity;

import jakarta.persistence.*;
import tkoy.practice.springbootpractice.enums.LogType;

import java.time.LocalDateTime;

@Entity
@Table(name = "mail_logs")
public class MailLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "VARCHAR(10)")
    private LogType type;

    @Column(updatable = false)
    private LocalDateTime createdOn;

    protected MailLog() {}

    public MailLog(User user, LogType type) {
        this.user = user;
        this.type = type;
    }

    @PrePersist
    protected void onCreate() {
        this.createdOn = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public LogType getType() { return type; }
    public void setType(LogType type) { this.type = type; }

    public LocalDateTime getCreatedOn() { return createdOn; }
    public void setCreatedOn(LocalDateTime createdOn) { this.createdOn = createdOn; }

}
