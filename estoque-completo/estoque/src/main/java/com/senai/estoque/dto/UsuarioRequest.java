package com.senai.estoque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @NotBlank(message = "O login é obrigatório")
        @Size(max = 50, message = "O login deve ter no máximo 50 caracteres")
        String login,

        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 4, max = 50, message = "A senha deve ter entre 4 e 50 caracteres")
        String senha) {
}
