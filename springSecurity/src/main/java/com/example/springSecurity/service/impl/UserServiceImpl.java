package com.example.springSecurity.service.impl;

import com.example.springSecurity.entity.AppUser;
import com.example.springSecurity.repository.UserRepository;
import com.example.springSecurity.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AppUser createUser(AppUser appUser) {
        AppUser newUser = new AppUser();
        newUser.setUsername(appUser.getUsername());
        newUser.setPassword(passwordEncoder.encode(appUser.getPassword()));
        newUser.setRole(appUser.getRole());
        return userRepository.save(newUser);
    }
}
