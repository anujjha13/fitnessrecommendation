package com.anuj.fitnessrecommendation.service;

import org.springframework.stereotype.Service;
import com.anuj.fitnessrecommendation.Repository.UserRepository;
import com.anuj.fitnessrecommendation.dto.RegisterRequest;
import com.anuj.fitnessrecommendation.model.User;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    // public UserService(UserRepository userRepository) {
    //     this.userRepository = userRepository;
    // }

    public User register(RegisterRequest request) {
        // Here you can add any validation or business logic before saving the user to the database
        // User user = new User();
        // user.setFirstName(request.getFirstName());
        // user.setLastName(request.getLastName());
        // user.setEmail(request.getEmail());
        // user.setPassword(request.getPassword());
        // user.setGender(request.getGender());
        // user.setCreatedAt(LocalDateTime.now());
        // user.setUpdatedAt(LocalDateTime.now());
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(request.getPassword())
                .gender(request.getGender())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return userRepository.save(user);
    }
}
