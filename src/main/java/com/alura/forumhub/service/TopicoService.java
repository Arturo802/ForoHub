package com.alura.forumhub.service;

import com.alura.forumhub.domain.topicos.DatosListadoTopicoConCurso;
import com.alura.forumhub.domain.topicos.Topico;
import com.alura.forumhub.domain.topicos.TopicoRepository;
import com.alura.forumhub.domain.usuarios.Usuario;
import com.alura.forumhub.infra.security.dto.ActualizarTopicoDTO;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;

    public TopicoService(TopicoRepository topicoRepository) {
        this.topicoRepository = topicoRepository;
    }

    public List<DatosListadoTopicoConCurso> listar() {
        return topicoRepository.findAll().stream()
                .map(t -> new DatosListadoTopicoConCurso(
                        t.getId(),
                        t.getTitulo(),
                        t.getMensaje(),
                        t.getEstado().toString(),
                        t.getCurso().getNombre()
                ))
                .toList();
    }

    @Transactional
    public void eliminarTopico(Long id, Usuario usuarioAutenticado) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));

        if (!topico.getAutor().getId().equals(usuarioAutenticado.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tienes permiso para eliminar este tópico");
        }

        topicoRepository.delete(topico);
    }

    @Transactional
    public Topico actualizarTopico(Long id, ActualizarTopicoDTO dto, Usuario usuarioAutenticado) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));

        if (!topico.getAutor().getId().equals(usuarioAutenticado.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tienes permiso para actualizar este tópico");
        }

        topico.setTitulo(dto.titulo());
        topico.setMensaje(dto.mensaje());

        return topico;
    }
}

