package com.progic.api_usuario.rest;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.progic.api_usuario.entity.UsuarioEntity;
import com.progic.api_usuario.service.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioRest {
	
    @Autowired
    private UsuarioService usuarioService;
    
    @PostMapping
    public ResponseEntity<UsuarioEntity> criarUsuario(@Valid @RequestBody UsuarioEntity usuarioEntity) {
        if (usuarioService.pesquisarPorEmail(usuarioEntity.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }
        UsuarioEntity entity = usuarioService.salvarUsuario(usuarioEntity);
        return ResponseEntity.ok(entity);
    }

    @GetMapping
    public Page<UsuarioEntity> listarUsuarios(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        return usuarioService.pesquisarUsuarios(page, size, sortBy);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UsuarioEntity> buscarPorId(@PathVariable Long id) {
        return usuarioService.pesquisarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<UsuarioEntity> atualizarUsuario(@PathVariable Long id, @Valid @RequestBody UsuarioEntity usuario) {
        Optional<UsuarioEntity> usuarioBD = usuarioService.pesquisarPorId(id);
        if (usuarioBD.isPresent()) {
            UsuarioEntity newUsuario = usuarioBD.get();
            newUsuario.setNome(usuario.getNome());
            newUsuario.setEmail(usuario.getEmail());
            return ResponseEntity.ok(usuarioService.salvarUsuario(newUsuario));
        } else {
            return ResponseEntity.notFound().build();
        }        
    }

 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> ExcluirUsuario(@PathVariable Long id) {
        if (!usuarioService.pesquisarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        usuarioService.excluir(id);
        return ResponseEntity.noContent().build();
    }

}
