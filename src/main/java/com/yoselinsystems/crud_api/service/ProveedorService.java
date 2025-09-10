package com.yoselinsystems.crud_api.service;

import com.yoselinsystems.crud_api.entity.Person;
import com.yoselinsystems.crud_api.entity.Proveedor;

import java.util.List;
import java.util.Optional;

public interface ProveedorService {

    Proveedor saveProveedor(Proveedor proveedor);

    Proveedor updateProveedor(Proveedor proveedor);

    List<Proveedor> getProveedor();

    Optional<Proveedor> getProveedorById(Long id);

    void deleteProveedor(Long id);
}
