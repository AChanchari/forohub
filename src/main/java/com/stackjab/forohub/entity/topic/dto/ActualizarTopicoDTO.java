package com.stackjab.forohub.entity.topic.dto;

import com.stackjab.forohub.entity.topic.Estado;

public record ActualizarTopicoDTO(

        String titulo,
        String mensaje,
        Estado estado,
        Long cursoId
) {


}
