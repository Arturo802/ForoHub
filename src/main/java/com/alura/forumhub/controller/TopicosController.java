package com.alura.forumhub.controller;

import com.alura.forumhub.domain.cursos.CursoRepository;
import com.alura.forumhub.domain.topicos.*;
import com.alura.forumhub.domain.usuarios.Usuario;
import com.alura.forumhub.domain.usuarios.UsuarioRepository;
import com.alura.forumhub.infra.security.dto.DatosTopicoDTO;
import com.alura.forumhub.infra.security.dto.ActualizarTopicoDTO;
import com.alura.forumhub.service.TopicoService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicosController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private UsuarioRepository userRepository;

    @Autowired
    private TopicoService topicoService;

    @GetMapping
    @Cacheable(value = "topicoslist")
    public ResponseEntity<?> listar(@RequestParam(required = false) String cursoNombre,
                                    @PageableDefault(sort = "creationDate", direction = Sort.Direction.DESC) Pageable paginacion) {

        if (cursoNombre != null) {
            Page<Topico> topicos = topicoRepository.findByCursoNombre(cursoNombre, paginacion);
            return ResponseEntity.ok(TopicoDTO.convert(topicos));
        } else {
            List<Topico> topicos = topicoRepository.findAll();
            List<DatosListadoTopicoConCurso> resultado = topicos.stream()
                    .map(topico -> {
                        String curso = topico.getCurso() != null ? topico.getCurso().getNombre() : "Curso no asignado";
                        String autor = topico.getAutor() != null ? topico.getAutor().getNombre() : "Autor desconocido";
                        return new DatosListadoTopicoConCurso(
                                topico.getId(),
                                topico.getTitulo(),
                                topico.getMensaje(),
                                curso,
                                autor
                        );
                    })
                    .toList();

            return ResponseEntity.ok(resultado);
        }
    }

    @PostMapping
    @Transactional
    @CacheEvict(value = "topicoslist", allEntries = true)
    public ResponseEntity<TopicoDTO> registro(@RequestBody @Valid TopicoFormu formu,
                                              UriComponentsBuilder uriBuilder) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) authentication.getPrincipal();

        if (!formu.getIdusuario().equals(usuario.getId())) {
            return ResponseEntity.status(403).build();
        }

        Topico topico = formu.toTopico(cursoRepository, userRepository);
        topicoRepository.save(topico);

        URI uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new TopicoDTO(topico));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoDetalleDTO> detalle(@PathVariable Long id) {
        Optional<Topico> topico = topicoRepository.findById(id);
        return topico.map(value -> ResponseEntity.ok(new TopicoDetalleDTO(value)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Transactional
    @CacheEvict(value = "topicoslist", allEntries = true)
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) authentication.getPrincipal();

        topicoService.eliminarTopico(id, usuario);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @Transactional
    @CacheEvict(value = "topicoslist", allEntries = true)
    public ResponseEntity<DatosTopicoDTO> actualizar(@PathVariable Long id,
                                                     @RequestBody @Valid ActualizarTopicoDTO dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) authentication.getPrincipal();

        Topico actualizado = topicoService.actualizarTopico(id, dto, usuario);
        return ResponseEntity.ok(new DatosTopicoDTO(actualizado));
    }
}
