package com.alura.forumhub.domain.topicos;

public enum TopicoEstado {
    NO_RESPONDIDO("Pendiente"),
    RESPONDIDO("Respondido"),
    CERRADO("Cerrado");

    private final String descripcion;

    TopicoEstado(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
