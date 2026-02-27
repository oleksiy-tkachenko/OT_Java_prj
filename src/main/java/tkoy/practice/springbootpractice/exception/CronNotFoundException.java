package tkoy.practice.springbootpractice.exception;

public class CronNotFoundException extends RuntimeException {
    public CronNotFoundException(Long id) {
        super("Cron job " + id + " not found");
    }
}
