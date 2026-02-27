package tkoy.practice.springbootpractice.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDateTime;

@JsonPropertyOrder({"username", "email", "count", "first", "last"})
public class UserStatsDto {
    private String username;
    private String email;
    private CountDto count;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime first;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime last;

    public UserStatsDto(String username, String email,
                        long rest, long cron,
                        LocalDateTime first, LocalDateTime last) {
        this.username = username;
        this.email = email;
        this.count = new CountDto(rest, cron);
        this.first = first;
        this.last = last;
    }

    public String getUsername() {return username;}
    public String getEmail() {return email;}
    public CountDto getCount() {return count;}
    public LocalDateTime getFirst() {return first;}
    public LocalDateTime getLast() {return last;}
}
