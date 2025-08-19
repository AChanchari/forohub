package com.stackjab.forohub.entity.topic.repository;

import com.stackjab.forohub.entity.topic.Estado;
import com.stackjab.forohub.entity.topic.Topic;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicRepo extends JpaRepository<Topic, Long> {

    Page<Topic> findAll(Pageable pageable);

    Page<Topic> findAllByEstadoIsNot(Estado estado, Pageable pageable);

    Boolean existsByTituloAndMensaje(String titulo, String mensaje);

    Topic findByTitulo(String titulo);

}