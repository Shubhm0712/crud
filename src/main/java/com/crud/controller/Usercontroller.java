package com.crud.controller;

import com.crud.Entity.User;
import com.crud.service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class Usercontroller {

    @Autowired
    private Userservice userservice;

    // ✅ CREATE (POST)
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = userservice.createUser(user);
        return ResponseEntity.ok(savedUser);
    }

    // ✅ READ ALL (GET)
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userservice.getAllUsers();
        return ResponseEntity.ok(users);
    }

    // ✅ READ BY ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userservice.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ UPDATE (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        User updatedUser = userservice.updateUser(id, userDetails);
        return ResponseEntity.ok(updatedUser);
    }

    // ✅ DELETE (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userservice.deleteuser(id);
        return ResponseEntity.ok("User deleted successfully with ID: " + id);
    }
}
