package com.meconnect.medconnect.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardDTO {


    private Long usuarios;

    private Long medicos;

    private Long pacientes;

    private Long consultas;

    private Long prontuarios;


}
