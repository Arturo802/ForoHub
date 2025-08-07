package com.alura.forumhub.domain.preguntas;

import com.alura.forumhub.domain.topicos.Topico;
import com.alura.forumhub.domain.usuarios.Usuario;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "preguntas")
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String contenido;

    private String titulo;
    private String mensaje;

    private LocalDateTime fecha = LocalDateTime.now();

    @ManyToOne
    private Usuario autor;

    @ManyToOne
    private Topico topico;

    // Constructores

    public Pregunta() {}

    public Pregunta(Long id, String titulo, String mensaje, String contenido, Usuario autor, Topico topico, LocalDateTime fecha) {
        this.id = id;
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.contenido = contenido;
        this.autor = autor;
        this.topico = topico;
        this.fecha = fecha != null ? fecha : LocalDateTime.now();
    }

    // Getters

    public Long getId() { return id; }

    public String getTitulo() { return titulo; }

    public String getMensaje() { return mensaje; }

    public String getContenido() { return contenido; }

    public Usuario getAutor() { return autor; }

    public Topico getTopico() { return topico; }

    public LocalDateTime getFecha() { return fecha; }

    // Setters

    public void setId(Long id) { this.id = id; }

    public void setTitulo(String titulo) { this.titulo = titulo; }

    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public void setContenido(String contenido) { this.contenido = contenido; }

    public void setAutor(Usuario autor) { this.autor = autor; }

    public void setTopico(Topico topico) { this.topico = topico; }

    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    // equals & hashCode por id

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pregunta)) return false;
        Pregunta pregunta = (Pregunta) o;
        return Objects.equals(id, pregunta.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
