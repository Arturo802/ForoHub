package com.alura.forumhub.infra.security.dto;

import jakarta.validation.constraints.NotBlank;

public record ActualizarTopicoDTO(
        @NotBlank String titulo,
        @NotBlank String mensaje
) {}
