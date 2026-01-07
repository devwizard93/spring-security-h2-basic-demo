package com.example.springSecurity.controller;


import com.example.springSecurity.entity.AppUser;
import com.example.springSecurity.repository.UserRepository;
import com.example.springSecurity.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public AppUser createUser(@RequestBody AppUser appUser) {
        return userService.createUser(appUser);
    }


    @GetMapping("/public")
    public String publicEndpoint() {
        return "Endpoint público ✔";
    }

    // Endpoint protegido
    @GetMapping("/private")
    public String privateEndpoint() {
        return "Endpoint protegido 🔒";
    }

}
