package com.meconnect.medconnect.controller;

import com.meconnect.medconnect.entity.Medico;
import com.meconnect.medconnect.repository.MedicoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    private final MedicoRepository medicoRepository;

    public MedicoController(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    @GetMapping
    public List<Medico> listarTodos() {
        return medicoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Medico buscarPorId(@PathVariable Long id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico não encontrado"));
    }

    @PostMapping
    public Medico cadastrar(@RequestBody Medico medico) {
        return medicoRepository.save(medico);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        medicoRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Medico atualizar(@PathVariable Long id,
                            @RequestBody Medico medicoAtualizado) {

        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico não encontrado"));

        medico.setNome(medicoAtualizado.getNome());
        medico.setCrm(medicoAtualizado.getCrm());
        medico.setEspecialidade(medicoAtualizado.getEspecialidade());
        medico.setEmail(medicoAtualizado.getEmail());
        medico.setTelefone(medicoAtualizado.getTelefone());

        return medicoRepository.save(medico);
    }
}
