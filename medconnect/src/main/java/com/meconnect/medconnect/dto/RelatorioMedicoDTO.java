package com.meconnect.medconnect.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RelatorioMedicoDTO {

    private String medico;
    private Long quantidadeConsultas;
}
