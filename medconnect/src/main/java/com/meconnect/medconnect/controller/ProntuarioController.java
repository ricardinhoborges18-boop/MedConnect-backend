package com.meconnect.medconnect.controller;

import com.meconnect.medconnect.entity.Prontuario;
import com.meconnect.medconnect.repository.ProntuarioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prontuarios")
public class ProntuarioController {

    private final ProntuarioRepository prontuarioRepository;

    public ProntuarioController(ProntuarioRepository prontuarioRepository) {
        this.prontuarioRepository = prontuarioRepository;
    }

    @GetMapping
    public List<Prontuario> listarTodos() {
        return prontuarioRepository.findAll();
    }

    @GetMapping("/{id}")
    public Prontuario buscarPorId(@PathVariable Long id) {
        return prontuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prontuário não encontrado"));
    }

    @PostMapping
    public Prontuario cadastrar(@RequestBody Prontuario prontuario) {
        return prontuarioRepository.save(prontuario);
    }

    @PutMapping("/{id}")
    public Prontuario atualizar(@PathVariable Long id,
                                @RequestBody Prontuario atualizado) {

        Prontuario prontuario = prontuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prontuário não encontrado"));

        prontuario.setDiagnostico(atualizado.getDiagnostico());
        prontuario.setPrescricao(atualizado.getPrescricao());
        prontuario.setObservacoes(atualizado.getObservacoes());
        prontuario.setDataRegistro(atualizado.getDataRegistro());

        return prontuarioRepository.save(prontuario);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        prontuarioRepository.deleteById(id);
    }
}