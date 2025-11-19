package org.uber.userservice.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @PostMapping
    public ResponseEntity<String> createUser(String userId) {
        // Implementation goes here
        return null;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<String> getUser(@PathVariable Long userId) {
        // Implementation goes here
        return null;
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(String userId) {
        // Implementation goes here
        return null;
    }




}
