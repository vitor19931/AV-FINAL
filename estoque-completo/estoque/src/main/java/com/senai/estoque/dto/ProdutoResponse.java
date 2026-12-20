package com.senai.estoque.dto;

import com.senai.estoque.model.Produto;

import java.math.BigDecimal;

public record ProdutoResponse(
        Long id,
        String nome,
        Integer quantidade,
        BigDecimal preco,
        Long categoriaId,
        String categoriaNome,
        Long usuarioId,
        String usuarioNome) {

    public static ProdutoResponse from(Produto p) {
        return new ProdutoResponse(
                p.getId(),
                p.getNome(),
                p.getQuantidade(),
                p.getPreco(),
                p.getCategoria().getId(),
                p.getCategoria().getNome(),
                p.getUsuario().getId(),
                p.getUsuario().getNome());
    }
}
