package com.alura.forumhub.domain.topicos;

import com.alura.forumhub.domain.cursos.Curso;
import com.alura.forumhub.domain.cursos.CursoRepository;
import com.alura.forumhub.domain.usuarios.Usuario;
import com.alura.forumhub.domain.usuarios.UsuarioRepository;
import com.alura.forumhub.infra.errors.CursoNotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TopicoFormu {

    @NotBlank
    private String titulo;

    @NotBlank
    private String mensaje;

    @NotBlank
    private String nombreCurso;

    @NotNull
    private Long idusuario;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public Long getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(Long idusuario) {
        this.idusuario = idusuario;
    }

    public Topico toTopico(CursoRepository cursoRepository, UsuarioRepository usuarioRepository) {
        Curso curso = cursoRepository.findByNombre(nombreCurso)
                .orElseThrow(() -> new CursoNotFoundException(nombreCurso));

        Usuario autor = usuarioRepository.findById(idusuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con el ID: " + idusuario));

        return new Topico(
                null,
                titulo,
                mensaje,
                null,
                autor,
                curso,
                TopicoEstado.NO_RESPONDIDO
        );
    }
}
