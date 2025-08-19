package com.stackjab.forohub.entity.course.dto;
import com.stackjab.forohub.entity.course.Category;

public record ActualizarCursoDTO(
        String name,
        Category category,
        Boolean active
) {
}
