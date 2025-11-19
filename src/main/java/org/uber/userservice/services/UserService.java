package org.uber.userservice.services;

public class UserService {

    public String createUser(String userId) {
        // Implementation goes here
        return "User created: " + userId;
    }

    public String getUser(Long userId) {
        // Implementation goes here
        return "User details for ID: " + userId;
    }
    public String deleteUser(String userId) {
        // Implementation goes here
        return "User deleted: " + userId;
    }


}
