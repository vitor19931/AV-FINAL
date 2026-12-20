package com.senai.estoque.controller;

import com.senai.estoque.dto.CategoriaRequest;
import com.senai.estoque.dto.CategoriaResponse;
import com.senai.estoque.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<CategoriaResponse> listar(@RequestParam(required = false) String nome) {
        return categoriaService.listar(nome);
    }

    @GetMapping("/{id}")
    public CategoriaResponse buscar(@PathVariable Long id) {
        return categoriaService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaResponse cadastrar(@Valid @RequestBody CategoriaRequest req) {
        return categoriaService.cadastrar(req);
    }

    @PutMapping("/{id}")
    public CategoriaResponse alterar(@PathVariable Long id, @Valid @RequestBody CategoriaRequest req) {
        return categoriaService.alterar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        categoriaService.excluir(id);
    }
}
