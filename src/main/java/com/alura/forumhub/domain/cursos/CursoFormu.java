package com.alura.forumhub.domain.cursos;

import jakarta.validation.constraints.NotBlank;

public class CursoFormu {

    @NotBlank
    private String nombre;

    @NotBlank
    private String categoria;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}

