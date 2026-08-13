package com.medicare.Santiago.repository;

import com.medicare.Santiago.domain.CitaMedica;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {

    List<CitaMedica> findByActiva(Boolean activa);

    List<CitaMedica> findByFechaBetweenOrderByFechaAsc(
            LocalDate fechaInicio,
            LocalDate fechaFin
    );

    List<CitaMedica> findByEspecialidadContainingIgnoreCase(
            String especialidad
    );
}