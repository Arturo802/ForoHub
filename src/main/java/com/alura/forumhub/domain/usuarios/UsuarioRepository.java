package com.alura.forumhub.domain.usuarios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>, UserDetailsService {

    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail(String email); // 👈 Asegúrate de tener este método

    @Override
    default UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    }
}
