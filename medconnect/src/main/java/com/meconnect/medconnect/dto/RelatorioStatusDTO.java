package com.meconnect.medconnect.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RelatorioStatusDTO {

    private String status;
    private Long quantidade;
}