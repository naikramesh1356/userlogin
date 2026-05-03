package com.user.userlogin.controller;


import com.user.userlogin.model.User;
import com.user.userlogin.service.UserService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {


    private final UserService service;

    public AuthController(UserService service){
        this.service = service;

    }

    @PostMapping("/register")
    public User register(@PathVariable User user){
        return service.register(user);
    }
}
