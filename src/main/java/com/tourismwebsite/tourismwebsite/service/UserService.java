package com.tourismwebsite.tourismwebsite.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.tourismwebsite.tourismwebsite.model.User;
import com.tourismwebsite.tourismwebsite.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public User login(String username, String password) {

        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password))
                .orElse(null);
    }
    public java.util.List<User> getAllUsers() {
    return userRepository.findAll();
}
}