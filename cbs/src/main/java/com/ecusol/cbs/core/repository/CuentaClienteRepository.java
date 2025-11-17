// core/repository/CuentaClienteRepository.java
package com.ecusol.cbs.core.repository;

import com.ecusol.cbs.core.model.CuentaCliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CuentaClienteRepository extends JpaRepository<CuentaCliente, Integer> {
    Optional<CuentaCliente> findByNumeroCuenta(String numeroCuenta);
}
