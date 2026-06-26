package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.demo.repository.UserRepository;
import com.example.demo.model.User;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository repo;

    public UserController(UserRepository repo){
         this.repo = repo;
    }

    @GetMapping
    public List<User> all(){
        return repo.findAll();
    }
}