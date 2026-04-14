package com.example.javaspringproject.controller;

import com.example.javaspringproject.entity.User;
import com.example.javaspringproject.service.JournalistService;
import com.example.javaspringproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserController {
    private final UserService userService;
    private final JournalistService journalistService;



    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        userService.registr(user);
        return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);
    }

    @GetMapping("/journalists")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(journalistService.getAll(), HttpStatus.OK);

    }
    @PostMapping("/register-admin")
    public ResponseEntity<?> registerAdmin(@RequestBody User user) {
        userService.registerAdmin(user);
        return new ResponseEntity<>("Admin registered successfully", HttpStatus.CREATED);
    }

}




