package com.medicare.Santiago.serviceimpl;

import com.medicare.Santiago.domain.Rol;
import com.medicare.Santiago.repository.RolRepository;
import com.medicare.Santiago.service.RolService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RolServiceImpl implements RolService {

    private final RolRepository accesoRoles;

    public RolServiceImpl(RolRepository accesoRoles) {
        this.accesoRoles = accesoRoles;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rol> listarRoles() {
        return accesoRoles.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Rol obtenerRolPorId(Long id) {
        return accesoRoles.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Rol obtenerRolPorNombre(String nombre) {
        return accesoRoles.findByNombre(nombre).orElse(null);
    }

    @Override
    @Transactional
    public void guardarRol(Rol rol) {
        accesoRoles.save(rol);
    }

    @Override
    @Transactional
    public void eliminarRol(Long id) {
        accesoRoles.deleteById(id);
    }
}