package com.medicare.Santiago.controllers;

import com.medicare.Santiago.domain.Rol;
import com.medicare.Santiago.service.RolService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles")
public class RolController {

    private final RolService gestionRoles;

    public RolController(RolService gestionRoles) {
        this.gestionRoles = gestionRoles;
    }

    @GetMapping("/listado")
    public String listar(Model model) {
        model.addAttribute("roles", gestionRoles.listarRoles());
        return "roles/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("rol", new Rol());
        return "roles/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(Rol rol) {
        gestionRoles.guardarRol(rol);
        return "redirect:/roles/listado";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("rol", gestionRoles.obtenerRolPorId(id));
        return "roles/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        gestionRoles.eliminarRol(id);
        return "redirect:/roles/listado";
    }

    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("rol", gestionRoles.obtenerRolPorId(id));
        return "roles/detalle";
    }
}