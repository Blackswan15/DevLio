package com.devlio.devlio.Service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.devlio.devlio.DTO.UserResponse;
import com.devlio.devlio.Repository.UserRepository;
import com.devlio.devlio.entity.User;
@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public boolean isLogged(String email){
        return userRepository.existsByEmail(email);
    }
    public Optional<User> getUserByEmail(String email){
        return userRepository.findByEmail(email);
    }
    public Optional<UserResponse> getUserResponseByEmail(String email){
        return userRepository.findByEmail(email)
        .map(user->new UserResponse(user.getId(),user.getName(),user.getEmail()));
    }
}
