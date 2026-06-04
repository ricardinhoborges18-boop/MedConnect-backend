package com.meconnect.medconnect.repository;

import com.meconnect.medconnect.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
