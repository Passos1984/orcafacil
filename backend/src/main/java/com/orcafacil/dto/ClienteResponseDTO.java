package com.orcafacil.dto;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String telefone,
        String email,
        String endereco) {
}