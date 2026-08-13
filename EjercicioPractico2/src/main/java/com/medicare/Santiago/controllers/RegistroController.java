package com.medicare.Santiago.controllers;

import com.medicare.Santiago.domain.Rol;
import com.medicare.Santiago.domain.Usuario;
import com.medicare.Santiago.service.RolService;
import com.medicare.Santiago.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistroController {

    private final UsuarioService gestionUsuarios;
    private final RolService gestionRoles;

    public RegistroController(
            UsuarioService gestionUsuarios,
            RolService gestionRoles) {

        this.gestionUsuarios = gestionUsuarios;
        this.gestionRoles = gestionRoles;
    }

    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {

        model.addAttribute("usuario", new Usuario());

        return "seguridad/registro";
    }

    @PostMapping("/registro/guardar")
    public String guardarRegistro(Usuario usuario) {

        Rol rolPaciente =
                gestionRoles.obtenerRolPorNombre("PACIENTE");

        usuario.setRol(rolPaciente);
        usuario.setActivo(true);

        gestionUsuarios.guardarUsuario(usuario);

        return "redirect:/login?registro";
    }
}