package com.meconnect.medconnect.controller;

import com.meconnect.medconnect.dto.DashboardDTO;
import com.meconnect.medconnect.repository.ConsultaRepository;
import com.meconnect.medconnect.repository.MedicoRepository;
import com.meconnect.medconnect.repository.PacienteRepository;
import com.meconnect.medconnect.repository.ProntuarioRepository;
import com.meconnect.medconnect.repository.UsuarioRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {


    private final UsuarioRepository usuarioRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;
    private final ConsultaRepository consultaRepository;
    private final ProntuarioRepository prontuarioRepository;

    public DashboardController(
            UsuarioRepository usuarioRepository,
            MedicoRepository medicoRepository,
            PacienteRepository pacienteRepository,
            ConsultaRepository consultaRepository,
            ProntuarioRepository prontuarioRepository) {

        this.usuarioRepository = usuarioRepository;
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
        this.consultaRepository = consultaRepository;
        this.prontuarioRepository = prontuarioRepository;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public DashboardDTO dashboard() {

        return DashboardDTO.builder()
                .usuarios(usuarioRepository.count())
                .medicos(medicoRepository.count())
                .pacientes(pacienteRepository.count())
                .consultas(consultaRepository.count())
                .prontuarios(prontuarioRepository.count())
                .build();
    }


}
