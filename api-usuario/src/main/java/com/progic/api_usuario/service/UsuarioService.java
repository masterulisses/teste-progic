package com.progic.api_usuario.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.progic.api_usuario.entity.UsuarioEntity;
import com.progic.api_usuario.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    
    public UsuarioEntity salvarUsuario(UsuarioEntity usuario) {
        return usuarioRepository.save(usuario);
    }

    public Page<UsuarioEntity> pesquisarUsuarios(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return usuarioRepository.findAll(pageable);
    }

    public Optional<UsuarioEntity> pesquisarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public void excluir(Long id) {
        usuarioRepository.deleteById(id);
    }

    public Optional<UsuarioEntity> pesquisarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

}

