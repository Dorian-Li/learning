package com.example.library.controller;

import com.example.library.entity.User;
import com.example.library.service.impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    UserServiceImpl userServiceImpl;
    @GetMapping("/user")
    public List<User> listUsers(){
        return userServiceImpl.listUsers();
    }
}
