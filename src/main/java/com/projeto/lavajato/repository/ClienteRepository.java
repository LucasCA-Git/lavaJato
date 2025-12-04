package com.projeto.lavajato.repository;

import com.projeto.lavajato.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // aqui você pode criar métodos personalizados, se quiser
    // exemplo: List<Cliente> findByNome(String nome);
}
