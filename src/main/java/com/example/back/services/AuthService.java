package com.example.back.services;


import com.example.back.Dtos.AuthResponse;
import com.example.back.Dtos.LoginRequest;
import com.example.back.Dtos.RegisterRequest;
import com.example.back.Jwt.JwtService;
import com.example.back.entity.Role;
import com.example.back.entity.User;
import com.example.back.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        User user=userRepository.findByUsername(request.getUsername()).orElseThrow();
        String token=jwtService.getToken((UserDetails) user);
        return AuthResponse.builder()
            .token(token)
                .role(user.getRole().toString())
            .build();

    }

    public AuthResponse register(RegisterRequest request) {
        Optional<User> userDb=userRepository.findByUsername(request.getUsername());
        if (userDb.isPresent()) {
            if (request.getPassword() != null
            && request.getPassword() != "") {
                userDb.get().setPassword(passwordEncoder.encode(request.getPassword()));
            }

            userDb.get().setRole(request.getRole());
            userDb.get().setUsername(request.getUsername());
            userDb.get().setFirstname(request.getFirstname());
            userDb.get().setLastname(request.getLastname());
            updateUser(userDb.get().getId(),userDb.get());
            return AuthResponse.builder()
                    .token(jwtService.getToken((UserDetails) userDb.get()))
                    .build();
        }else{
            User user = User.builder()
                    .username(request.getUsername())
                    .password(passwordEncoder.encode( request.getPassword()))
                    .firstname(request.getFirstname())
                    .lastname(request.getLastname())
                    .role(request.getRole())
                    .build();

            userRepository.save(user);

            return AuthResponse.builder()
                    .token(jwtService.getToken((UserDetails) user))
                    .build();
        }

        
    }

    // Crear un nuevo usuario
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // Obtener todos los usuarios
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Obtener un usuario por ID
    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }

    // Actualizar un usuario existente
    public User updateUser(Integer id, User user) {
        if (userRepository.existsById(id)) {
            user.setId(id);
            return userRepository.save(user);
        }
        return null;
    }

    // Eliminar un usuario por ID
    public boolean deleteUser(Integer id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }


}
