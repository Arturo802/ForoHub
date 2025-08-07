package com.alura.forumhub.controller;

import com.alura.forumhub.domain.usuarios.Usuario;
import com.alura.forumhub.domain.usuarios.DatosRegistroUsuario;
import com.alura.forumhub.domain.usuarios.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/register")
public class RegistroController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    public void registrarUsuario(@RequestBody @Valid DatosRegistroUsuario datos) {
        String passwordCifrada = passwordEncoder.encode(datos.password());
        Usuario nuevoUsuario = new Usuario(datos.nombre(), datos.email(), passwordCifrada, datos.rol());
        usuarioRepository.save(nuevoUsuario);
        System.out.println("Usuario registrado: " + datos.email());
    }
}
