package com.medicare.Santiago.controllers;

import com.medicare.Santiago.service.CitaMedicaService;
import java.time.LocalDate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConsultasController {

    private final CitaMedicaService gestionConsultas;

    public ConsultasController(CitaMedicaService gestionConsultas) {
        this.gestionConsultas = gestionConsultas;
    }

    @GetMapping("/consultas")
    public String mostrarConsultas() {
        return "consultas/principal";
    }

    @GetMapping("/consultas/estado")
    public String buscarPorEstado(
            @RequestParam Boolean activa,
            Model model) {

        model.addAttribute(
                "resultados",
                gestionConsultas.buscarPorEstado(activa)
        );

        model.addAttribute(
                "tituloConsulta",
                activa ? "Citas activas" : "Citas inactivas"
        );

        return "consultas/principal";
    }

    @GetMapping("/consultas/fechas")
    public String buscarPorFechas(
            @RequestParam LocalDate fechaInicio,
            @RequestParam LocalDate fechaFin,
            Model model) {

        model.addAttribute(
                "resultados",
                gestionConsultas.buscarPorRangoFechas(
                        fechaInicio,
                        fechaFin
                )
        );

        model.addAttribute(
                "tituloConsulta",
                "Citas entre " + fechaInicio + " y " + fechaFin
        );

        return "consultas/principal";
    }

    @GetMapping("/consultas/especialidad")
    public String buscarPorEspecialidad(
            @RequestParam String especialidad,
            Model model) {

        model.addAttribute(
                "resultados",
                gestionConsultas.buscarPorEspecialidad(especialidad)
        );

        model.addAttribute(
                "tituloConsulta",
                "Resultados para: " + especialidad
        );

        return "consultas/principal";
    }
}