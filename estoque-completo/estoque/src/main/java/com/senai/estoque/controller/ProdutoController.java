package com.senai.estoque.controller;

import com.senai.estoque.dto.ProdutoRequest;
import com.senai.estoque.dto.ProdutoResponse;
import com.senai.estoque.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public List<ProdutoResponse> listar(@RequestParam(required = false) String nome) {
        return produtoService.listar(nome);
    }

    @GetMapping("/{id}")
    public ProdutoResponse buscar(@PathVariable Long id) {
        return produtoService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoResponse cadastrar(@Valid @RequestBody ProdutoRequest req, Principal principal) {
        return produtoService.cadastrar(req, principal.getName());
    }

    @PutMapping("/{id}")
    public ProdutoResponse alterar(@PathVariable Long id, @Valid @RequestBody ProdutoRequest req) {
        return produtoService.alterar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        produtoService.excluir(id);
    }
}
