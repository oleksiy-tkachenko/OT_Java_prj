package tkoy.practice.springbootpractice.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {
        super("User with id " + id + " not found");
    }
    public UserNotFoundException(String username, String email) {
        super("User with " +
                (username != null ? "username: " + username + " " : "") +
                (username != null && email != null ? "or " : "") +
                (email != null ? "email: " + email : "") +
                " not found");
    }
}
