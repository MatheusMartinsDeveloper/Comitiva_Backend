package com.matheus.comitiva.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.matheus.comitiva.user.dto.LoginDto;
import com.matheus.comitiva.user.dto.LoginResponseDto;
import com.matheus.comitiva.user.dto.RegisterUserDto;
import com.matheus.comitiva.user.dto.UserResponseDto;
import com.matheus.comitiva.user.service.UserService;
import jakarta.validation.Valid;

@RestController 
@RequestMapping ("/api/users")
@CrossOrigin (origins = "http://localhost:3000")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping ("/register")
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody RegisterUserDto dto) {
        UserResponseDto created = userService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginDto dto) {
        LoginResponseDto response = userService.login(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> me(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        UserResponseDto user = userService.findByTelephoneResponse(authentication.getName());
        return ResponseEntity.ok(user);
    }
}