package com.medicare.Santiago.serviceimpl;

import com.medicare.Santiago.domain.CitaMedica;
import com.medicare.Santiago.repository.CitaMedicaRepository;
import com.medicare.Santiago.service.CitaMedicaService;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CitaMedicaServiceImpl implements CitaMedicaService {

    private final CitaMedicaRepository accesoCitas;

    public CitaMedicaServiceImpl(CitaMedicaRepository accesoCitas) {
        this.accesoCitas = accesoCitas;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CitaMedica> listarCitas() {
        return accesoCitas.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CitaMedica obtenerCitaPorId(Long id) {
        return accesoCitas.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void guardarCita(CitaMedica citaMedica) {
        accesoCitas.save(citaMedica);
    }

    @Override
    @Transactional
    public void eliminarCita(Long id) {
        accesoCitas.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CitaMedica> buscarPorEstado(Boolean activa) {
        return accesoCitas.findByActiva(activa);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CitaMedica> buscarPorRangoFechas(
            LocalDate fechaInicio,
            LocalDate fechaFin) {

        return accesoCitas.findByFechaBetweenOrderByFechaAsc(
                fechaInicio,
                fechaFin
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<CitaMedica> buscarPorEspecialidad(String especialidad) {
        return accesoCitas.findByEspecialidadContainingIgnoreCase(especialidad);
    }
}