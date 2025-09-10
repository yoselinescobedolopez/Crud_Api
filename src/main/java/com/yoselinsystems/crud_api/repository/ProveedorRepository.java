package com.yoselinsystems.crud_api.repository;

import com.yoselinsystems.crud_api.entity.Person;
import com.yoselinsystems.crud_api.entity.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
}
