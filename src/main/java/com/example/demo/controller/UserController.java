package com.example.demo.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping("/{id}")
    public ResponseEntity<String> getUser(@PathVariable Long id) {
        // TODO: Fetch user from database
        return ResponseEntity.ok("User details for ID: " + id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody String userDetails) {
        // TODO: Update user in database
        return ResponseEntity.ok("User updated: " + id);
    }
}
