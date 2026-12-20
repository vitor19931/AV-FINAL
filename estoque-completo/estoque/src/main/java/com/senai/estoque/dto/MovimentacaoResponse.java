package com.senai.estoque.dto;

import com.senai.estoque.model.Movimentacao;
import com.senai.estoque.model.TipoMovimentacao;

import java.time.LocalDateTime;

public record MovimentacaoResponse(
        Long id,
        Long produtoId,
        String produtoNome,
        TipoMovimentacao tipo,
        Integer quantidade,
        LocalDateTime dataHora,
        Long usuarioId,
        String usuarioNome,
        Integer estoqueAtual) {

    public static MovimentacaoResponse from(Movimentacao m) {
        return new MovimentacaoResponse(
                m.getId(),
                m.getProduto().getId(),
                m.getProduto().getNome(),
                m.getTipo(),
                m.getQuantidade(),
                m.getDataHora(),
                m.getUsuario().getId(),
                m.getUsuario().getNome(),
                m.getProduto().getQuantidade());
    }
}
