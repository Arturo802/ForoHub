package com.alura.forumhub.controller;


import com.alura.forumhub.domain.cursos.Curso;
import com.alura.forumhub.domain.cursos.CursoFormu;
import com.alura.forumhub.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @PostMapping
    public ResponseEntity<Curso> crearCurso(@RequestBody @Valid CursoFormu formu) {
        Curso curso = cursoService.registrarCurso(formu);
        return ResponseEntity.ok(curso);
    }
}

