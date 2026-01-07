package com.example.springSecurity.repository;

import com.example.springSecurity.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsername(String username);
    //Optional contenedor que puede tener un valor o estar vacio y se usa
    //para evitar nullPointerException



}
