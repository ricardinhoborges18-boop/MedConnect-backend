package com.meconnect.medconnect.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@RestController
public class TesteController {

    @GetMapping("/bcrypt")
    public String gerarHash() {
        return new BCryptPasswordEncoder()
                .encode("MedConnect@2026#Admin!74");
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String admin() {
        return "Área exclusiva do ADMIN";
    }

    @GetMapping("/teste")
    public String teste() {
        return "MEDCONNECT ONLINE";
    }
}