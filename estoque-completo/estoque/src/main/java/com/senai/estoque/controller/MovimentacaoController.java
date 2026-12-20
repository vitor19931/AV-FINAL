package com.senai.estoque.controller;

import com.senai.estoque.dto.MovimentacaoRequest;
import com.senai.estoque.dto.MovimentacaoResponse;
import com.senai.estoque.service.MovimentacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    @GetMapping
    public List<MovimentacaoResponse> historico(@RequestParam(required = false) String produto) {
        return movimentacaoService.historico(produto);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovimentacaoResponse registrar(@Valid @RequestBody MovimentacaoRequest req, Principal principal) {
        return movimentacaoService.registrar(req, principal.getName());
    }
}
