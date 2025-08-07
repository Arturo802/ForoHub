package com.alura.forumhub.infra.errors;

public class CursoNotFoundException extends RuntimeException {
    public CursoNotFoundException(String nombreCurso) {
        super("Curso no encontrado: " + nombreCurso);
    }
}

