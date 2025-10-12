package com.omega.mini_casino.user;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserByUsername(String username) {
        User user = userRepository.findUserByUsername(username);
        return user;
    }

    public void deposit(Long id, Double amount) {
        userRepository.depositById(id, amount);
        userRepository.flush();
    }

    public User createUser(User user) {
        User newUser = userRepository.save(user);
        userRepository.flush();
        return newUser;
    }
}
