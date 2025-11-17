// core/repository/TransaccionRepository.java
package com.ecusol.cbs.core.repository;

import com.ecusol.cbs.core.model.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransaccionRepository extends JpaRepository<Transaccion, Integer> {
    List<Transaccion> findByCuentaOrigenAndFechaTransaccionBetween(
            Integer cuentaOrigen,
            LocalDateTime desde,
            LocalDateTime hasta
    );
}
