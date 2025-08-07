package com.alura.forumhub.controller;

import com.alura.forumhub.domain.usuarios.UserAuthenticationData;
import com.alura.forumhub.domain.usuarios.Usuario;
import com.alura.forumhub.infra.security.TokenService;
import com.alura.forumhub.infra.security.dto.DatosJWT;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AutenticacionController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping
    public ResponseEntity<DatosJWT> autenticarUsuario(@RequestBody UserAuthenticationData datos) {
        var authToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.password());
        Authentication autenticacion = authenticationManager.authenticate(authToken);

        var usuario = (Usuario) autenticacion.getPrincipal();
        String token = tokenService.generateToken(usuario);

        return ResponseEntity.ok(new DatosJWT(token));
    }
}
