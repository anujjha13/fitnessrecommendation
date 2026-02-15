package com.anuj.fitnessrecommendation.service;

import org.springframework.stereotype.Service;
import com.anuj.fitnessrecommendation.Repository.UserRepository;
import com.anuj.fitnessrecommendation.model.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    // public UserService(UserRepository userRepository) {
    //     this.userRepository = userRepository;
    // }

    public User register(User user) {
        // Here you can add any validation or business logic before saving the user to the database
        return userRepository.save(user);
    }
}
