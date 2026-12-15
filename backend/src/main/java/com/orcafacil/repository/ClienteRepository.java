package com.orcafacil.repository;

import com.orcafacil.entity.Cliente;
import com.orcafacil.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    List<Cliente> findByUsuario(Usuario usuario);

    List<Cliente> findByNomeContainingIgnoreCaseAndUsuario(String nome, Usuario usuario);
}