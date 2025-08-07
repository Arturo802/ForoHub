package com.alura.forumhub.domain.cursos;

public record CursoDTO(Long id, String nombre, String categoria) {
    public CursoDTO(Curso curso) {
        this(curso.getId(), curso.getNombre(), curso.getCategoria());
    }
}

