package tkoy.practice.springbootpractice.dto;

public class CountDto {
    private long rest;
    private long cron;

    public CountDto(long rest, long cron) {
        this.rest = rest;
        this.cron = cron;
    }

    public long getRest() {return rest;}
    public long getCron() {return cron;}
}
