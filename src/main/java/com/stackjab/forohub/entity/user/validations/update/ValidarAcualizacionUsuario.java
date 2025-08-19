package com.stackjab.forohub.entity.user.validations.update;

import com.stackjab.forohub.entity.user.dto.ActualizarUserDTO;
import com.stackjab.forohub.entity.user.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarAcualizacionUsuario implements ValidarActualizacionUsuario {

    @Autowired
    private UserRepo repo;

    public void validate(ActualizarUserDTO data) {

    }
}
