package com.medicare.Santiago.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccesoController {

    @GetMapping("/login")
    public String mostrarLogin() {
        return "seguridad/login";
    }

    @GetMapping("/acceso-denegado")
    public String accesoDenegado() {
        return "seguridad/acceso-denegado";
    }
}