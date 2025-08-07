package com.alura.forumhub.domain.preguntas;

import com.alura.forumhub.domain.usuarios.Usuario;

public class PreguntaDTO {

    private String titulo;
    private String mensaje;
    private String autor;

    // Constructor con campos separados
    public PreguntaDTO(String titulo, String mensaje, Usuario usuario) {
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.autor = usuario.getNombre(); //  extrae el nombre del autor
    }

    //  Constructor que recibe directamente una instancia de Pregunta
    public PreguntaDTO(Pregunta pregunta) {
        this.titulo = pregunta.getTitulo();
        this.mensaje = pregunta.getMensaje();
        this.autor = pregunta.getAutor().getNombre(); // asegura que autor sea un Usuario
    }

    // Getters
    public String getTitulo() {
        return titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getAutor() {
        return autor;
    }
}
