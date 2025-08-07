package com.alura.forumhub.domain.topicos;



public record DatosListadoTopicoConCurso(
        Long id,
        String titulo,
        String mensaje,
        String curso,
        String autor
) {
    public DatosListadoTopicoConCurso(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getCurso() != null ? topico.getCurso().getNombre() : "Curso no asignado",
                topico.getAutor() != null ? topico.getAutor().getNombre() : "Autor desconocido"
        );
    }
}
