package com.senai.estoque.dto;

import com.senai.estoque.model.Usuario;

public record UsuarioResponse(Long id, String nome, String login) {

    public static UsuarioResponse from(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNome(), u.getLogin());
    }
}
