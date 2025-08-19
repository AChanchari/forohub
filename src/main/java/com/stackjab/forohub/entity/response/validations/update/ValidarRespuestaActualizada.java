package com.stackjab.forohub.entity.response.validations.update;

import com.stackjab.forohub.entity.response.dto.ActualizarRespuestaDTO;

public interface ValidarRespuestaActualizada {
    void validate(ActualizarRespuestaDTO data, Long respuestaId);
}
