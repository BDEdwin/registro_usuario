package com.registro.registro_usuarios.repository;

import com.registro.registro_usuarios.model.Usuario;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String Email);
    Optional<Usuario> findByDocumento(String documento);


    boolean existsByEmail(String email);
    boolean existsByDocumento(String documento);
}
