package com.meconnect.medconnect.repository;

import com.meconnect.medconnect.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
}