package com.registro.registro_usuarios.controller;

import com.registro.registro_usuarios.model.Usuario;
import com.registro.registro_usuarios.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioRepository usuarioRepository;
    public UsuarioController(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Usuario usuario){
        if(usuarioRepository.existsByEmail(usuario.getEmail())){
            return ResponseEntity.status((HttpStatus.CONFLICT))
                    .body("Ya existe un usuario con este email.");
        }
        if(usuarioRepository.existsByDocumento(usuario.getDocumento())){
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un usuario con este documento.");
        }
        Usuario guardado = usuarioRepository.save(usuario);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(guardado);
    }
    @GetMapping
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscar(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
