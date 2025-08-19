package com.stackjab.forohub.entity.topic.validations.create;

import com.stackjab.forohub.entity.topic.dto.CrearTopicoDTO;
import com.stackjab.forohub.entity.user.repository.UserRepo;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarTopicoUsuario implements ValidarTopicoCreado {

    @Autowired
    private UserRepo userRepo;

    @Override
    public void validate(CrearTopicoDTO data) {
        var usuario = userRepo.findById(data.usuarioId())
                .orElseThrow(() -> new ValidationException("Ése usuario no existe"));

        if (!usuario.isEnabled()) {
            throw new ValidationException("Éste usuario fue inhabilitado");
        }

    }
}
