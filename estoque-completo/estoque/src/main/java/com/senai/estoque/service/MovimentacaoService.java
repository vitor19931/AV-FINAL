package com.senai.estoque.service;

import com.senai.estoque.dto.MovimentacaoRequest;
import com.senai.estoque.dto.MovimentacaoResponse;
import com.senai.estoque.exception.RecursoNaoEncontradoException;
import com.senai.estoque.exception.RegraNegocioException;
import com.senai.estoque.model.Movimentacao;
import com.senai.estoque.model.Produto;
import com.senai.estoque.model.TipoMovimentacao;
import com.senai.estoque.model.Usuario;
import com.senai.estoque.repository.MovimentacaoRepository;
import com.senai.estoque.repository.ProdutoRepository;
import com.senai.estoque.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final ProdutoRepository produtoRepository;
    private final UsuarioRepository usuarioRepository;

    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository,
                               ProdutoRepository produtoRepository,
                               UsuarioRepository usuarioRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.produtoRepository = produtoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public MovimentacaoResponse registrar(MovimentacaoRequest req, String loginUsuario) {
        Usuario usuario = usuarioRepository.findByLogin(loginUsuario)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário autenticado não encontrado."));

        Produto produto = produtoRepository.buscarParaAtualizar(req.produtoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado."));

        if (req.quantidade() == null || req.quantidade() <= 0) {
            throw new RegraNegocioException("A quantidade movimentada deve ser maior que zero.");
        }

        int atual = produto.getQuantidade();
        if (req.tipo() == TipoMovimentacao.SAIDA) {
            if (req.quantidade() > atual) {
                throw new RegraNegocioException("Saída não permitida: estoque disponível de \""
                        + produto.getNome() + "\" é " + atual + " unidade(s).");
            }
            produto.setQuantidade(atual - req.quantidade());
        } else {
            produto.setQuantidade(atual + req.quantidade());
        }
        produtoRepository.save(produto);

        Movimentacao m = new Movimentacao();
        m.setProduto(produto);
        m.setUsuario(usuario);
        m.setTipo(req.tipo());
        m.setQuantidade(req.quantidade());
        m.setDataHora(LocalDateTime.now());
        return MovimentacaoResponse.from(movimentacaoRepository.save(m));
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoResponse> historico(String nomeProduto) {
        List<Movimentacao> lista = (nomeProduto == null || nomeProduto.isBlank())
                ? movimentacaoRepository.findAllByOrderByDataHoraDescIdDesc()
                : movimentacaoRepository.findByProdutoNomeContainingIgnoreCaseOrderByDataHoraDescIdDesc(nomeProduto.trim());
        return lista.stream().map(MovimentacaoResponse::from).toList();
    }
}
