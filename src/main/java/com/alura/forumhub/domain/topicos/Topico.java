package com.alura.forumhub.domain.topicos;

import com.alura.forumhub.domain.cursos.Curso;
import com.alura.forumhub.domain.respuesta.Respuesta;
import com.alura.forumhub.domain.usuarios.Usuario;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "topicos")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String titulo;

    @NotBlank
    private String mensaje;

    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    private TopicoEstado estado = TopicoEstado.NO_RESPONDIDO;

    @ManyToOne
    @JoinColumn(name = "usuario_id")  // Coincide con la FK definida en la tabla
    private Usuario autor;

    @ManyToOne
    @JoinColumn(name = "curso_id")  //  Esta es la clave del curso en la tabla
    private Curso curso;

    @OneToMany(mappedBy = "topico", cascade = CascadeType.ALL)
    private List<Respuesta> respuestas = new ArrayList<>();

    // Constructores
    public Topico() {
    }

    public Topico(Long id, String titulo, String mensaje, LocalDateTime fecha, Usuario autor, Curso curso, TopicoEstado estado) {
        this.id = id;
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.fechaCreacion = fecha != null ? fecha : LocalDateTime.now();
        this.autor = autor;
        this.curso = curso;
        this.estado = estado;
    }

    // Getters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getMensaje() { return mensaje; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public TopicoEstado getEstado() { return estado; }
    public Usuario getAutor() { return autor; }
    public Curso getCurso() { return curso; }
    public List<Respuesta> getRespuestas() { return respuestas; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public void setEstado(TopicoEstado estado) { this.estado = estado; }
    public void setAutor(Usuario autor) { this.autor = autor; }
    public void setCurso(Curso curso) { this.curso = curso; }
    public void setRespuestas(List<Respuesta> respuestas) { this.respuestas = respuestas; }

    // equals & hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Topico)) return false;
        Topico topico = (Topico) o;
        return Objects.equals(id, topico.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
