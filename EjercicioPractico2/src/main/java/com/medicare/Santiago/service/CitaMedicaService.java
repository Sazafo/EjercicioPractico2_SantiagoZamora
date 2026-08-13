package com.medicare.Santiago.service;

import com.medicare.Santiago.domain.CitaMedica;
import java.time.LocalDate;
import java.util.List;

public interface CitaMedicaService {

    List<CitaMedica> listarCitas();

    CitaMedica obtenerCitaPorId(Long id);

    void guardarCita(CitaMedica citaMedica);

    void eliminarCita(Long id);

    List<CitaMedica> buscarPorEstado(Boolean activa);

    List<CitaMedica> buscarPorRangoFechas(
            LocalDate fechaInicio,
            LocalDate fechaFin
    );

    List<CitaMedica> buscarPorEspecialidad(String especialidad);
}