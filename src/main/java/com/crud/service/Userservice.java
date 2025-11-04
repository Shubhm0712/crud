package com.crud.service;

import com.crud.Entity.User;
import com.crud.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Userservice {

    @Autowired
    private UserRepository userRepository;

    // ✅ CREATE
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // ✅ READ all
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ READ by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // ✅ UPDATE
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

        user.setUsername(userDetails.getUsername());
        user.setRollno(userDetails.getRollno());
        user.setPassword(userDetails.getPassword());

        return userRepository.save(user);
    }

    // ✅ DELETE
    public void deleteuser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with ID: " + id);
        }
        userRepository.deleteById(id);
    }
}
