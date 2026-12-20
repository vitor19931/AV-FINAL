package com.senai.estoque.service;

import com.senai.estoque.dto.CategoriaRequest;
import com.senai.estoque.dto.CategoriaResponse;
import com.senai.estoque.exception.RecursoNaoEncontradoException;
import com.senai.estoque.exception.RegraNegocioException;
import com.senai.estoque.model.Categoria;
import com.senai.estoque.repository.CategoriaRepository;
import com.senai.estoque.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final ProdutoRepository produtoRepository;

    public CategoriaService(CategoriaRepository categoriaRepository, ProdutoRepository produtoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponse> listar(String nome) {
        List<Categoria> lista = (nome == null || nome.isBlank())
                ? categoriaRepository.findAllByOrderByNomeAsc()
                : categoriaRepository.findByNomeContainingIgnoreCaseOrderByNomeAsc(nome.trim());
        return lista.stream().map(CategoriaResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public CategoriaResponse buscar(Long id) {
        return CategoriaResponse.from(obter(id));
    }

    public CategoriaResponse cadastrar(CategoriaRequest req) {
        Categoria c = new Categoria();
        preencher(c, req);
        return CategoriaResponse.from(categoriaRepository.save(c));
    }

    public CategoriaResponse alterar(Long id, CategoriaRequest req) {
        Categoria c = obter(id);
        preencher(c, req);
        return CategoriaResponse.from(categoriaRepository.save(c));
    }

    public void excluir(Long id) {
        Categoria c = obter(id);
        if (produtoRepository.existsByCategoriaId(id)) {
            throw new RegraNegocioException(
                    "Não é possível excluir a categoria \"" + c.getNome() + "\": existem produtos associados a ela.");
        }
        categoriaRepository.delete(c);
    }

    private Categoria obter(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada."));
    }

    private void preencher(Categoria c, CategoriaRequest req) {
        c.setNome(req.nome().trim());
        String desc = req.descricao() == null ? null : req.descricao().trim();
        c.setDescricao(desc == null || desc.isEmpty() ? null : desc);
    }
}
