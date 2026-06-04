package com.meconnect.medconnect.controller;
import com.meconnect.medconnect.entity.Notificacao;
import com.meconnect.medconnect.repository.NotificacaoRepository;
import java.time.LocalDateTime;
import com.meconnect.medconnect.entity.Consulta;
import com.meconnect.medconnect.repository.ConsultaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaRepository consultaRepository;
    private final NotificacaoRepository notificacaoRepository;
    public ConsultaController(
            ConsultaRepository consultaRepository,
            NotificacaoRepository notificacaoRepository) {

        this.consultaRepository = consultaRepository;
        this.notificacaoRepository = notificacaoRepository;
    }

    @GetMapping
    public List<Consulta> listarTodas() {
        return consultaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Consulta buscarPorId(@PathVariable Long id) {
        return consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));
    }

    @PostMapping
    public Consulta cadastrar(@RequestBody Consulta consulta) {

        Consulta consultaSalva = consultaRepository.save(consulta);

        Notificacao notificacao = Notificacao.builder()
                .titulo("Nova consulta agendada")
                .mensagem("Uma nova consulta foi agendada para "
                        + consultaSalva.getDataConsulta())
                .lida(false)
                .dataEnvio(LocalDateTime.now())
                .build();

        notificacaoRepository.save(notificacao);

        return consultaSalva;
    }

    @PutMapping("/{id}")
    public Consulta atualizar(@PathVariable Long id,
                              @RequestBody Consulta consultaAtualizada) {

        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));

        consulta.setDataConsulta(consultaAtualizada.getDataConsulta());
        consulta.setStatus(consultaAtualizada.getStatus());
        consulta.setObservacoes(consultaAtualizada.getObservacoes());

        return consultaRepository.save(consulta);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        consultaRepository.deleteById(id);
    }
}