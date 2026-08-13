package com.medicare.Santiago.service;

import com.medicare.Santiago.domain.Usuario;
import java.util.List;

public interface UsuarioService {

    List<Usuario> listarUsuarios();

    Usuario obtenerUsuarioPorId(Long id);

    void guardarUsuario(Usuario usuario);

    void eliminarUsuario(Long id);

    Usuario buscarPorEmail(String email);
}