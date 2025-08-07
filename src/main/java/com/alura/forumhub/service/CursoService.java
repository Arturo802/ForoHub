package com.alura.forumhub.service;



import com.alura.forumhub.domain.cursos.Curso;
import com.alura.forumhub.domain.cursos.CursoFormu;
import com.alura.forumhub.domain.cursos.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public Curso registrarCurso(CursoFormu formu) {
        if (cursoRepository.findByNombre(formu.getNombre()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Curso ya existe");
        }

        Curso curso = new Curso();
        curso.setNombre(formu.getNombre());
        curso.setCategoria(formu.getCategoria());

        return cursoRepository.save(curso);
    }
}

