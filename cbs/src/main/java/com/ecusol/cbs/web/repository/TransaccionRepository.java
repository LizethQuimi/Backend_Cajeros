package com.ecusol.cbs.web.repository;

import com.ecusol.cbs.web.model.CuentaCliente;
import com.ecusol.cbs.web.model.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.List;

public interface TransaccionRepository extends JpaRepository<Transaccion, Integer> {

    List<Transaccion> findByCuentaOrigenOrCuentaDestinoAndFechaTransaccionBetween(
            CuentaCliente origen,
            CuentaCliente destino,
            OffsetDateTime desde,
            OffsetDateTime hasta
    );
}
