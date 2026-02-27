package tkoy.practice.springbootpractice.util;

public class PaginationValidation {
    public static void validate(int page, int pageSize) {
        if (page < 0) throw new IllegalArgumentException("Page number cannot be negative");
        if (pageSize < 1 || pageSize > 100) throw new IllegalArgumentException("Page size must be between 1 and 100");
    }
}
