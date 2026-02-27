package tkoy.practice.springbootpractice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import tkoy.practice.springbootpractice.entity.User;
import tkoy.practice.springbootpractice.exception.UserAlreadyExistsException;
import tkoy.practice.springbootpractice.exception.UserNotFoundException;
import tkoy.practice.springbootpractice.repository.UserRepository;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private boolean isUserInDatabase(User user){
        return userRepository.findByUsernameOrEmail(user.getUsername(), user.getEmail()).isPresent();
    };

    public User searchUser(String username, String email) {

        return userRepository.findByUsernameOrEmail(username, email)
                .orElseThrow(() -> new UserNotFoundException(username, email));
    }

    public Page<User> getUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.findAllByOrderByCreatedOnDesc(pageable);
    }

    public User createUser(User user) {
        user.setUsername(user.getUsername().toLowerCase());
        user.setEmail(user.getEmail().toLowerCase());
        if(isUserInDatabase(user)){ throw new UserAlreadyExistsException(); }
        return userRepository.save(user);

    }

    public User updateUser(Long id, User updatedUser) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        updatedUser.setEmail(updatedUser.getEmail().toLowerCase());
        updatedUser.setUsername(updatedUser.getUsername().toLowerCase());
        if(isUserInDatabase(updatedUser)){ throw new UserAlreadyExistsException(); }
        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setEmail(updatedUser.getEmail());

        return userRepository.save(existingUser);
    }

    public void deleteUser(Long id) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        userRepository.delete(existingUser);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
