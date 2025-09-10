package com.yoselinsystems.crud_api.repository;

import com.yoselinsystems.crud_api.entity.Proveedor;
import com.yoselinsystems.crud_api.entity.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}
