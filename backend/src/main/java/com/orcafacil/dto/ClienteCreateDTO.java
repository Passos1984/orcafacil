package com.orcafacil.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ClienteCreateDTO(
        @NotBlank @Size(max = 100) String nome,
        @NotBlank @Size(max = 20) String telefone,
        @Email @Size(max = 150) String email,
        @Size(max = 255) String endereco,
        @NotNull Long usuarioId) {
}