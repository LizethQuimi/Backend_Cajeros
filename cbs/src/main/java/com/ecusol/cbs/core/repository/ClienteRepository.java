// core/repository/ClienteRepository.java
package com.ecusol.cbs.core.repository;

import com.ecusol.cbs.core.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    Optional<Cliente> findByUsuario(String usuario);
}
