package com.senai.estoque.controller;

import com.senai.estoque.dto.UsuarioRequest;
import com.senai.estoque.dto.UsuarioResponse;
import com.senai.estoque.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse cadastrar(@Valid @RequestBody UsuarioRequest req) {
        return usuarioService.cadastrar(req);
    }

    @GetMapping("/me")
    public UsuarioResponse me(Principal principal) {
        return usuarioService.buscarPorLogin(principal.getName());
    }
}
