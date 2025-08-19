package com.stackjab.forohub.controller;

import com.stackjab.forohub.entity.course.Course;
import com.stackjab.forohub.entity.course.dto.ActualizarCursoDTO;
import com.stackjab.forohub.entity.course.dto.CrearCursoDTO;
import com.stackjab.forohub.entity.course.dto.DetalleCursoDTO;
import com.stackjab.forohub.entity.course.repository.CourseRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/cursos")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @PostMapping
    @Transactional
    //@Operation(summary = "Registrar un nuevo curso")
    public ResponseEntity<DetalleCursoDTO> crearTopico(@RequestBody @Valid CrearCursoDTO crearCursoDTO,
                                                       UriComponentsBuilder uriBuilder) {
        Course course = new Course(crearCursoDTO);
        courseRepository.save(course);
        var uri = uriBuilder.path("/cursos/{id}").buildAndExpand(course.getId()).toUri();
        return ResponseEntity.created(uri).body(new DetalleCursoDTO(course));
    }

    @GetMapping("/all")
    public ResponseEntity<Page<DetalleCursoDTO>> listarCursos(Pageable pageable) {
        var paginas = courseRepository.findAll(pageable).map(DetalleCursoDTO::new);
        return ResponseEntity.ok(paginas);
    }

    @GetMapping
    public ResponseEntity<Page<Course>> listarCursosActivos(Pageable pageable) {
        var pagina = courseRepository.findAllByActiveTrue(pageable);
        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleCursoDTO> listarUnCurso(@PathVariable Long id) {
        Course curso = (Course) courseRepository.getReferenceById(id);
        var datosDelCurso = new DetalleCursoDTO(
                curso.getId(),
                curso.getName(),
                curso.getCategory(),
                curso.getActive()
        );
        return ResponseEntity.ok(datosDelCurso);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DetalleCursoDTO> actualizarCurso(@RequestBody ActualizarCursoDTO actualizarCursoDTO , @PathVariable long id) {
        Course course = (Course) courseRepository.getReferenceById(id);

        course.actualizarCurso(actualizarCursoDTO);

        var datosCurso = new DetalleCursoDTO(
                course.getId(),
                course.getName(),
                course.getCategory(),
                course.getActive()
        );
        return ResponseEntity.ok(datosCurso);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminarCurso(@PathVariable long id) {
        Course curso = (Course) courseRepository.getReferenceById(id);
        curso.eliminarCurso();
        return ResponseEntity.noContent().build();
    }
}