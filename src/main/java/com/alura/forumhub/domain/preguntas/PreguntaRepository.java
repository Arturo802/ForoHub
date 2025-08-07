package com.alura.forumhub.domain.preguntas;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PreguntaRepository extends JpaRepository<Pregunta, Long> {
    List<Pregunta> findByTopicoId(Long topicoId);
}

