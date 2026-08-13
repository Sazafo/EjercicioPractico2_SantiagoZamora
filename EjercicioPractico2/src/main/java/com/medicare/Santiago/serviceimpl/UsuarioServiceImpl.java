package com.medicare.Santiago.serviceimpl;

import com.medicare.Santiago.domain.Usuario;
import com.medicare.Santiago.repository.UsuarioRepository;
import com.medicare.Santiago.service.CorreoService;
import com.medicare.Santiago.service.UsuarioService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository accesoUsuarios;
    private final CorreoService correoService;

    public UsuarioServiceImpl(
            UsuarioRepository accesoUsuarios,
            CorreoService correoService) {

        this.accesoUsuarios = accesoUsuarios;
        this.correoService = correoService;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> listarUsuarios() {
        return accesoUsuarios.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario obtenerUsuarioPorId(Long id) {
        return accesoUsuarios.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void guardarUsuario(Usuario usuario) {

        // Verifica si el usuario es nuevo
        boolean nuevoRegistro = usuario.getId() == null;

        // Guarda el usuario
        accesoUsuarios.save(usuario);

        // Si es nuevo, envía correo de bienvenida
        if (nuevoRegistro && usuario.getEmail() != null) {

            correoService.enviarBienvenida(
                    usuario.getEmail(),
                    usuario.getNombre()
            );
        }
    }

    @Override
    @Transactional
    public void eliminarUsuario(Long id) {
        accesoUsuarios.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario buscarPorEmail(String email) {
        return accesoUsuarios.findByEmail(email).orElse(null);
    }
}