package com.meconnect.medconnect.controller;

import com.meconnect.medconnect.dto.LoginRequest;
import com.meconnect.medconnect.entity.Usuario;
import com.meconnect.medconnect.repository.UsuarioRepository;
import com.meconnect.medconnect.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;

    public AuthController(
            JwtService jwtService,
            UsuarioRepository usuarioRepository,
            BCryptPasswordEncoder passwordEncoder) {

        this.jwtService = jwtService;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        Usuario usuario =
                usuarioRepository.findByEmail(
                                request.getEmail())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.UNAUTHORIZED,
                                        "Usuário não encontrado"));

        if (!passwordEncoder.matches(
                request.getSenha(),
                usuario.getSenha())) {

                throw new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Senha inválida");
            }

        return jwtService.gerarToken(
                usuario.getEmail(),
                usuario.getPerfil());
        }
    }