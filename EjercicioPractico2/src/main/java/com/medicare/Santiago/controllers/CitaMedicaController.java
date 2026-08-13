package com.medicare.Santiago.controllers;

import com.medicare.Santiago.domain.CitaMedica;
import com.medicare.Santiago.service.CitaMedicaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/citas")
public class CitaMedicaController {

    private final CitaMedicaService gestionCitas;

    public CitaMedicaController(CitaMedicaService gestionCitas) {
        this.gestionCitas = gestionCitas;
    }

    @GetMapping("/listado")
    public String listar(Model model) {
        model.addAttribute("citas", gestionCitas.listarCitas());
        return "citas/listado";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("cita", new CitaMedica());
        return "citas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(CitaMedica cita) {
        gestionCitas.guardarCita(cita);
        return "redirect:/citas/listado";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute(
                "cita",
                gestionCitas.obtenerCitaPorId(id)
        );

        return "citas/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        gestionCitas.eliminarCita(id);
        return "redirect:/citas/listado";
    }

    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute(
                "cita",
                gestionCitas.obtenerCitaPorId(id)
        );

        return "citas/detalle";
    }
}