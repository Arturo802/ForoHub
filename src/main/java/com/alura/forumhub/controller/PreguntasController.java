package com.alura.forumhub.controller;

import com.alura.forumhub.domain.preguntas.Pregunta;
import com.alura.forumhub.domain.preguntas.PreguntaDTO;
import com.alura.forumhub.domain.preguntas.PreguntaFormu;
import com.alura.forumhub.domain.preguntas.PreguntaRepository;
import com.alura.forumhub.domain.topicos.TopicoRepository;
import com.alura.forumhub.domain.usuarios.Usuario;
import com.alura.forumhub.domain.usuarios.UsuarioRepository;
import com.alura.forumhub.infra.security.VerificadorDeRol;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/preguntas")
public class PreguntasController {

    @Autowired
    private PreguntaRepository preguntaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private VerificadorDeRol verificadorDeRol;

    @PostMapping
    @Transactional
    public ResponseEntity<?> registrar(@RequestBody @Valid PreguntaFormu form,
                                       UriComponentsBuilder uriBuilder,
                                       @AuthenticationPrincipal Usuario usuarioAutenticado) {

        if (!verificadorDeRol.tieneRolNormal(usuarioAutenticado)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Solo usuarios con rol NORMAL pueden publicar preguntas.");
        }

        var topico = topicoRepository.getReferenceById(form.getTopicoId());

        var pregunta = new Pregunta();
        pregunta.setContenido(form.getContenido());
        pregunta.setAutor(usuarioAutenticado);
        pregunta.setTopico(topico);
        pregunta.setFecha(LocalDateTime.now());

        preguntaRepository.save(pregunta);

        URI uri = uriBuilder.path("/preguntas/{id}").buildAndExpand(pregunta.getId()).toUri();
        return ResponseEntity.created(uri).body(new PreguntaDTO(pregunta));
    }

    @GetMapping("/topico/{id}")
    public ResponseEntity<List<PreguntaDTO>> verPreguntasDeTopico(@PathVariable Long id) {
        var preguntas = preguntaRepository.findByTopicoId(id);
        var listaDTO = preguntas.stream().map(PreguntaDTO::new).toList();
        return ResponseEntity.ok(listaDTO);
    }
}
