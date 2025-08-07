package com.alura.forumhub.domain.usuarios;

import jakarta.validation.constraints.NotBlank;

public record UserAuthenticationData(
        @NotBlank String login,
        @NotBlank String password
) {}
