package com.meconnect.medconnect.controller;

import com.meconnect.medconnect.dto.RelatorioMedicoDTO;
import com.meconnect.medconnect.dto.RelatorioStatusDTO;
import com.meconnect.medconnect.repository.ConsultaRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/relatorios")
public class RelatorioController {

    private final ConsultaRepository consultaRepository;

    public RelatorioController(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    @GetMapping("/consultas-status")
    @PreAuthorize("hasRole('ADMIN')")
    public List<RelatorioStatusDTO> consultasPorStatus() {
        return consultaRepository.contarConsultasPorStatus();
    }

    @GetMapping("/consultas-medico")
    @PreAuthorize("hasRole('ADMIN')")
    public List<RelatorioMedicoDTO> consultasPorMedico() {
        return consultaRepository.contarConsultasPorMedico();
    }
}