package com.tnsif.userservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserCustomerController {
    
    @Autowired
    private UserCustomerService userService;
    
    @PostMapping
    public ResponseEntity<UserCustomer> createUser(@RequestBody UserCustomer user) {
        UserCustomer createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<UserCustomer>> getAllUsers() {
        List<UserCustomer> users = userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<UserCustomer> getUserById(@PathVariable Long id) {
        UserCustomer user = userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }
    
    @GetMapping("/username/{username}")
    public ResponseEntity<UserCustomer> getUserByUsername(@PathVariable String username) {
        UserCustomer user = userService.getUserByUsername(username);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<UserCustomer> updateUser(
            @PathVariable Long id, 
            @RequestBody UserCustomer userDetails) {
        UserCustomer updatedUser = userService.updateUser(id, userDetails);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return new ResponseEntity<>("User deleted successfully!", HttpStatus.OK);
    }
}
