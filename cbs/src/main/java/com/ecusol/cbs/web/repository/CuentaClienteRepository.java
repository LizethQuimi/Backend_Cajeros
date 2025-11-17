package com.ecusol.cbs.web.repository;

import com.ecusol.cbs.web.model.CuentaCliente;
import com.ecusol.cbs.web.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CuentaClienteRepository extends JpaRepository<CuentaCliente, Integer> {

    List<CuentaCliente> findByClienteAndEstado(Cliente cliente, String estado);

    Optional<CuentaCliente> findByNumeroCuentaAndEstado(String numeroCuenta, String estado);
}
