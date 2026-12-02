package com.senai.estoque.service;

import com.senai.estoque.dto.UsuarioRequest;
import com.senai.estoque.dto.UsuarioResponse;
import com.senai.estoque.exception.RecursoNaoEncontradoException;
import com.senai.estoque.exception.RegraNegocioException;
import com.senai.estoque.model.Usuario;
import com.senai.estoque.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponse cadastrar(UsuarioRequest req) {
        String login = req.login().trim();
        if (usuarioRepository.existsByLogin(login)) {
            throw new RegraNegocioException("Já existe um usuário com este login.");
        }
        Usuario u = new Usuario();
        u.setNome(req.nome().trim());
        u.setLogin(login);
        u.setSenha(passwordEncoder.encode(req.senha()));
        return UsuarioResponse.from(usuarioRepository.save(u));
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscarPorLogin(String login) {
        Usuario u = usuarioRepository.findByLogin(login)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));
        return UsuarioResponse.from(u);
    }
}
