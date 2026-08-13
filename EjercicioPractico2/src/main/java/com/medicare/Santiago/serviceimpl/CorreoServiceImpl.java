package com.medicare.Santiago.serviceimpl;

import com.medicare.Santiago.service.CorreoService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class CorreoServiceImpl implements CorreoService {

    private final JavaMailSender servicioCorreo;

    public CorreoServiceImpl(JavaMailSender servicioCorreo) {
        this.servicioCorreo = servicioCorreo;
    }

    @Override
    public void enviarBienvenida(String correo, String nombre) {

        SimpleMailMessage mensaje = new SimpleMailMessage();

        mensaje.setTo(correo);
        mensaje.setSubject("Bienvenido a MediCare");

        mensaje.setText(
                "Hola " + nombre + ",\n\n"
                + "Tu cuenta ha sido creada correctamente en MediCare.\n"
                + "Ya puedes iniciar sesión y consultar los servicios disponibles.\n\n"
                + "Equipo MediCare"
        );

        servicioCorreo.send(mensaje);
    }
}