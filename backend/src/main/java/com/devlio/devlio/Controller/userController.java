package com.devlio.devlio.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.devlio.devlio.DTO.UserResponse;
import com.devlio.devlio.Service.UserService;
import com.devlio.devlio.entity.User;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api/users")
public class userController {
    private final UserService userService;
    
    public userController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getUser(@RequestParam String email) {
        return userService.getUserResponseByEmail(email)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }
    
        
}
