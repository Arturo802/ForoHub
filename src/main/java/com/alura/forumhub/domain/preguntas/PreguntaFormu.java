package com.alura.forumhub.domain.preguntas;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PreguntaFormu {

    @NotBlank
    private String contenido;

    @NotNull
    private Long topicoId;

    @NotNull
    private Long usuarioId;

    // Getters y setters
    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public Long getTopicoId() {
        return topicoId;
    }

    public void setTopicoId(Long topicoId) {
        this.topicoId = topicoId;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}

