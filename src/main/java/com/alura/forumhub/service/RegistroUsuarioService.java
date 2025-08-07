package com.alura.forumhub.service;

import com.alura.forumhub.domain.usuarios.DatosRegistroUsuario;
import com.alura.forumhub.domain.usuarios.Usuario;
import com.alura.forumhub.domain.usuarios.UsuarioRepository;
import com.alura.forumhub.domain.usuarios.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegistroUsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registrarUsuario(DatosRegistroUsuario datos) {
        if (usuarioRepository.existsByEmail(datos.email())) {
            throw new RuntimeException("Ya existe un usuario con ese correo.");
        }

        String passwordEncriptada = passwordEncoder.encode(datos.password());

        Usuario nuevoUsuario = new Usuario(
                datos.nombre(),
                datos.email(),
                passwordEncriptada,
                Rol.NORMAL
        );

        usuarioRepository.save(nuevoUsuario);
    }
}
