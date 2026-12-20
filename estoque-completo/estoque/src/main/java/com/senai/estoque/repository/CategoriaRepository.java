package com.senai.estoque.repository;

import com.senai.estoque.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findByNomeContainingIgnoreCaseOrderByNomeAsc(String nome);

    List<Categoria> findAllByOrderByNomeAsc();
}
