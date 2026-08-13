package com.medicare.Santiago.controllers;

import com.medicare.Santiago.domain.Usuario;
import com.medicare.Santiago.service.RolService;
import com.medicare.Santiago.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService gestionUsuarios;
    private final RolService gestionRoles;

    public UsuarioController(
            UsuarioService gestionUsuarios,
            RolService gestionRoles) {

        this.gestionUsuarios = gestionUsuarios;
        this.gestionRoles = gestionRoles;
    }

    @GetMapping("/listado")
    public String listar(Model model) {

        model.addAttribute(
                "usuarios",
                gestionUsuarios.listarUsuarios()
        );

        return "usuarios/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {

        model.addAttribute(
                "usuario",
                new Usuario()
        );

        model.addAttribute(
                "roles",
                gestionRoles.listarRoles()
        );

        return "usuarios/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(Usuario usuario) {

        gestionUsuarios.guardarUsuario(usuario);

        return "redirect:/usuarios/listado";
    }

    @GetMapping("/editar/{id}")
    public String editar(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "usuario",
                gestionUsuarios.obtenerUsuarioPorId(id)
        );

        model.addAttribute(
                "roles",
                gestionRoles.listarRoles()
        );

        return "usuarios/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(
            @PathVariable Long id) {

        gestionUsuarios.eliminarUsuario(id);

        return "redirect:/usuarios/listado";
    }

    @GetMapping("/detalle/{id}")
    public String detalle(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "usuario",
                gestionUsuarios.obtenerUsuarioPorId(id)
        );

        return "usuarios/detalle";
    }
}