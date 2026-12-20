package com.senai.estoque.dto;

import com.senai.estoque.model.TipoMovimentacao;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record MovimentacaoRequest(
        @NotNull(message = "O produto é obrigatório")
        Long produtoId,

        @NotNull(message = "O tipo de movimentação é obrigatório (ENTRADA ou SAIDA)")
        TipoMovimentacao tipo,

        @NotNull(message = "A quantidade é obrigatória")
        @Min(value = 1, message = "A quantidade movimentada deve ser maior que zero")
        Integer quantidade) {
}
