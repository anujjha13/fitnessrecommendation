package com.anuj.fitnessrecommendation.controller;

import org.springframework.web.bind.annotation.RestController;

import com.anuj.fitnessrecommendation.model.User;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.anuj.fitnessrecommendation.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor //it will generate constrcutor which is having final fields as parameter
@RequestMapping("/api/users")
public class AuthController {

    private final UserService userService;

    // public AuthController(UserService userService) {
    //     this.userService = userService;
    // } //we can use @ArgConstructor annotation

    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.register(user);
        
    }
}
