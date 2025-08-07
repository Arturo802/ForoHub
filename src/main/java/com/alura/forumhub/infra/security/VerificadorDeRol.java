package com.alura.forumhub.infra.security;

import org.springframework.stereotype.Component;
import com.alura.forumhub.domain.usuarios.Usuario;
import com.alura.forumhub.domain.usuarios.Rol;

@Component
public class VerificadorDeRol {

    public boolean tieneRolNormal(Usuario usuario) {
        return usuario.getRol() == Rol.NORMAL;
    }
}
