package com.yoselinsystems.crud_api.service;

import com.yoselinsystems.crud_api.entity.Articulo;
import com.yoselinsystems.crud_api.entity.Venta;

import java.util.List;
import java.util.Optional;

public interface VentaService {
    Venta saveVenta(Venta venta);

    Venta updateVenta(Venta venta);

    List<Venta> getAllVentas();

    Optional<Venta> getVentaById(Long id);

    void deleteVenta(Long id);
}
