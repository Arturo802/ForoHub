package com.alura.forumhub.domain.topicos;

import org.springframework.data.domain.Page;

import java.util.List;

public record TopicoDTO(Long id, String titulo, String mensaje, String autor) {
    public TopicoDTO(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getAutor().getNombre()
        );
    }

    public static List<TopicoDTO> convert(List<Topico> topicos) {
        return topicos.stream().map(TopicoDTO::new).toList();
    }

    public static Page<TopicoDTO> convert(Page<Topico> topicos) {
        return topicos.map(TopicoDTO::new);
    }
}
