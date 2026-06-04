package com.meconnect.medconnect.repository;

import com.meconnect.medconnect.dto.RelatorioMedicoDTO;
import com.meconnect.medconnect.dto.RelatorioStatusDTO;
import com.meconnect.medconnect.entity.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    @Query("SELECT new com.meconnect.medconnect.dto.RelatorioStatusDTO(c.status, COUNT(c)) " +
            "FROM Consulta c GROUP BY c.status")
    List<RelatorioStatusDTO> contarConsultasPorStatus();

    @Query("SELECT new com.meconnect.medconnect.dto.RelatorioMedicoDTO(c.medico.nome, COUNT(c)) " +
            "FROM Consulta c GROUP BY c.medico.nome")
    List<RelatorioMedicoDTO> contarConsultasPorMedico();
}