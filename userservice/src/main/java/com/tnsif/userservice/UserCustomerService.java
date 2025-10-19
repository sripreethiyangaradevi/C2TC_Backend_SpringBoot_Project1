package com.tnsif.userservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserCustomerService {

    @Autowired
    private UserCustomerRepository userRepository;

    public UserCustomer createUser(UserCustomer user) {
        user.setUserId(null);
        return userRepository.save(user);
    }

    public List<UserCustomer> getAllUsers() {
        return userRepository.findAll();
    }

    public UserCustomer getUserById(Long userId) {
        Optional<UserCustomer> user = userRepository.findById(userId);
        return user.orElseThrow(() ->
            new RuntimeException("User not found with id: " + userId));
    }

    public UserCustomer getUserByUsername(String username) {
        Optional<UserCustomer> user = userRepository.findByUsername(username);
        return user.orElseThrow(() ->
            new RuntimeException("User not found with username: " + username));
    }

    public UserCustomer updateUser(Long userId, UserCustomer userDetails) {
        UserCustomer user = getUserById(userId);

        if (userDetails.getFullName() != null && !userDetails.getFullName().isEmpty()) {
            user.setFullName(userDetails.getFullName());
        }
        if (userDetails.getEmail() != null && !userDetails.getEmail().isEmpty()) {
            user.setEmail(userDetails.getEmail());
        }
        if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
            user.setPassword(userDetails.getPassword());
        }
        if (userDetails.getPhoneNumber() != null && !userDetails.getPhoneNumber().isEmpty()) {
            user.setPhoneNumber(userDetails.getPhoneNumber());
        }
        if (userDetails.getAddress() != null && !userDetails.getAddress().isEmpty()) {
            user.setAddress(userDetails.getAddress());
        }
        if (userDetails.getRole() != null && !userDetails.getRole().isEmpty()) {
            user.setRole(userDetails.getRole());
        }
        if (userDetails.getUsername() != null && !userDetails.getUsername().isEmpty()) {
            user.setUsername(userDetails.getUsername());
        }

        return userRepository.save(user);
    }

    public void deleteUser(Long userId) {
        UserCustomer user = getUserById(userId);
        userRepository.delete(user);
    }
}
