package com.ecusol.cbs.admin.repository;

import com.ecusol.cbs.admin.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SucursalRepository extends JpaRepository<Sucursal, Integer> {
    boolean existsByCodigoUnico(String codigoUnico);
}
package com.ecusol.cbs.admin.repository;

import com.ecusol.cbs.admin.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SucursalRepository extends JpaRepository<Sucursal, Integer> {
}
