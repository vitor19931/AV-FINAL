package com.senai.estoque.repository;

import com.senai.estoque.model.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    List<Movimentacao> findAllByOrderByDataHoraDescIdDesc();

    List<Movimentacao> findByProdutoNomeContainingIgnoreCaseOrderByDataHoraDescIdDesc(String nome);

    boolean existsByProdutoId(Long produtoId);
}
