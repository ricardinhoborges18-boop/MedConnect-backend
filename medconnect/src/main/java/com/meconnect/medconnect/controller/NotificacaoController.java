package com.meconnect.medconnect.controller;

import com.meconnect.medconnect.entity.Notificacao;
import com.meconnect.medconnect.repository.NotificacaoRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notificacoes")
public class NotificacaoController {

    private final NotificacaoRepository notificacaoRepository;

    public NotificacaoController(NotificacaoRepository notificacaoRepository) {
        this.notificacaoRepository = notificacaoRepository;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Notificacao> listarTodas() {
        return notificacaoRepository.findAll();
    }

    @GetMapping("/usuario/{usuarioId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MEDICO') or hasRole('PACIENTE')")
    public List<Notificacao> listarPorUsuario(@PathVariable Long usuarioId) {
        return notificacaoRepository.findByUsuarioId(usuarioId);
    }

    @PutMapping("/{id}/lida")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MEDICO') or hasRole('PACIENTE')")
    public Notificacao marcarComoLida(@PathVariable Long id) {
        Notificacao notificacao = notificacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notificação não encontrada"));

        notificacao.setLida(true);

        return notificacaoRepository.save(notificacao);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void excluir(@PathVariable Long id) {
        notificacaoRepository.deleteById(id);
    }
}