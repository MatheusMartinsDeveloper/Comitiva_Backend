package com.matheus.comitiva.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.matheus.comitiva.security.JwtService;
import com.matheus.comitiva.user.dto.LoginDto;
import com.matheus.comitiva.user.dto.LoginResponseDto;
import com.matheus.comitiva.user.dto.RegisterUserDto;
import com.matheus.comitiva.user.dto.UserResponseDto;
import com.matheus.comitiva.user.entity.User;
import com.matheus.comitiva.user.enums.UserRole;
import com.matheus.comitiva.user.repository.UserRepository;
import jakarta.transaction.Transactional;

@Service 
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional 
    public UserResponseDto register(RegisterUserDto dto) {
        String normalizedPhone = normalizeTelephone(dto.telephone());

        if (userRepository.existsByTelephone(normalizedPhone)) {
            throw new IllegalArgumentException("Já existe uma conta cadastrada com este telefone.");
        }

        User user = new User();
        user.setFullName(dto.fullName().trim());
        user.setTelephone(normalizedPhone);
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setEmail(dto.email() != null && !dto.email().isBlank() ? dto.email().trim() : null);
        user.setRole(UserRole.CLIENTE);
        user.setPoints(0);
        user.setWelcomePoints(1);
        user.setAlert(Boolean.TRUE.equals(dto.alert()));

        User saved = userRepository.save(user);
        return UserResponseDto.fromEntity(saved);
    }

    private String normalizeTelephone(String telephone) {
        if (telephone == null) {
            throw new IllegalArgumentException("Telefone é obrigatório.");
        }
        String digitsOnly = telephone.replaceAll("\\D", "");
        if (digitsOnly.length() < 10 || digitsOnly.length() > 13) {
            throw new IllegalArgumentException("Telefone inválido.");
        }
        return digitsOnly;
    }

    public LoginResponseDto login(LoginDto dto) {
        String normalizedPhone = dto.telephone().replaceAll("\\D", "");

        User user = userRepository.findByTelephone(normalizedPhone)
                .orElseThrow(() -> new IllegalArgumentException("Telefone ou senha inválidos."));

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new IllegalArgumentException("Telefone ou senha inválidos.");
        }

        String token = jwtService.generateToken(user);

        return new LoginResponseDto(
                token,
                "Bearer",
                UserResponseDto.fromEntity(user)
        );
    }

    public UserResponseDto findByTelephoneResponse(String telephone) {
        String normalizedPhone = telephone.replaceAll("\\D", "");

        User user = userRepository.findByTelephone(normalizedPhone)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        return UserResponseDto.fromEntity(user);
    }
}