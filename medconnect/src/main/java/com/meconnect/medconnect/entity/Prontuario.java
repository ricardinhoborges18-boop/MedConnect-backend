package com.meconnect.medconnect.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "prontuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prontuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "consulta_id")
    private Consulta consulta;

    @Column(length = 2000)
    private String diagnostico;

    @Column(length = 2000)
    private String prescricao;

    @Column(length = 2000)
    private String observacoes;

    private LocalDateTime dataRegistro;
}