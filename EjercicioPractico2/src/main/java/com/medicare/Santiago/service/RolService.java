package com.medicare.Santiago.service;

import com.medicare.Santiago.domain.Rol;
import java.util.List;

public interface RolService {

    List<Rol> listarRoles();

    Rol obtenerRolPorId(Long id);

    Rol obtenerRolPorNombre(String nombre);

    void guardarRol(Rol rol);

    void eliminarRol(Long id);
}