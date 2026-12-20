package com.senai.estoque.service;

import com.senai.estoque.dto.ProdutoRequest;
import com.senai.estoque.dto.ProdutoResponse;
import com.senai.estoque.exception.RecursoNaoEncontradoException;
import com.senai.estoque.exception.RegraNegocioException;
import com.senai.estoque.model.Categoria;
import com.senai.estoque.model.Produto;
import com.senai.estoque.model.Usuario;
import com.senai.estoque.repository.CategoriaRepository;
import com.senai.estoque.repository.MovimentacaoRepository;
import com.senai.estoque.repository.ProdutoRepository;
import com.senai.estoque.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;
    private final UsuarioRepository usuarioRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    public ProdutoService(ProdutoRepository produtoRepository,
                          CategoriaRepository categoriaRepository,
                          UsuarioRepository usuarioRepository,
                          MovimentacaoRepository movimentacaoRepository) {
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
        this.usuarioRepository = usuarioRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @Transactional(readOnly = true)
    public List<ProdutoResponse> listar(String nome) {
        List<Produto> lista = (nome == null || nome.isBlank())
                ? produtoRepository.findAllByOrderByNomeAsc()
                : produtoRepository.findByNomeContainingIgnoreCaseOrderByNomeAsc(nome.trim());
        return lista.stream().map(ProdutoResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ProdutoResponse buscar(Long id) {
        return ProdutoResponse.from(obter(id));
    }

    public ProdutoResponse cadastrar(ProdutoRequest req, String loginUsuario) {
        Usuario usuario = usuarioRepository.findByLogin(loginUsuario)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário autenticado não encontrado."));
        Produto p = new Produto();
        p.setUsuario(usuario);
        preencher(p, req);
        return ProdutoResponse.from(produtoRepository.save(p));
    }

    public ProdutoResponse alterar(Long id, ProdutoRequest req) {
        Produto p = obter(id);
        preencher(p, req);
        return ProdutoResponse.from(produtoRepository.save(p));
    }

    public void excluir(Long id) {
        Produto p = obter(id);
        if (movimentacaoRepository.existsByProdutoId(id)) {
            throw new RegraNegocioException(
                    "Não é possível excluir o produto \"" + p.getNome() + "\": ele possui movimentações registradas.");
        }
        produtoRepository.delete(p);
    }

    private Produto obter(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado."));
    }

    private void preencher(Produto p, ProdutoRequest req) {
        Categoria categoria = categoriaRepository.findById(req.categoriaId())
                .orElseThrow(() -> new RegraNegocioException("Categoria informada não existe."));
        p.setNome(req.nome().trim());
        p.setQuantidade(req.quantidade());
        p.setPreco(req.preco());
        p.setCategoria(categoria);
    }
}
