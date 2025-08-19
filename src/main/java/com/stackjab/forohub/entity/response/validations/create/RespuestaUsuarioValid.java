package com.stackjab.forohub.entity.response.validations.create;

import com.stackjab.forohub.entity.response.dto.CrearRespuestaDTO;
import com.stackjab.forohub.entity.user.repository.UserRepo;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RespuestaUsuarioValid implements ValidarRespuestaCreada {

    @Autowired
    private UserRepo repo;

    @Override
    public void validate(CrearRespuestaDTO data) {
        var usuario = repo.findById(data.usuarioId())
                .orElseThrow(() -> new ValidationException("Éste usuario no existe"));

        if (!usuario.isEnabled()) {
            throw new ValidationException("Éste usuario está deshabilitado");
        }
    }
}

