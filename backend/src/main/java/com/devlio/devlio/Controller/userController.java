package com.devlio.devlio.Controller;

import java.util.Optional;

import org.springframework.web.bind.annotation.RestController;

import com.devlio.devlio.Service.UserService;
import com.devlio.devlio.entity.User;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api/users")
public class userController {
    private final UserService userService;
    
    public userController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public Optional<User> getUsers(@RequestParam String email) {
        return userService.getUserByEmail(email);
    }
    
        
}
