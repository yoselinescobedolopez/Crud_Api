package com.yoselinsystems.crud_api.controller;

import com.yoselinsystems.crud_api.entity.Venta;
import com.yoselinsystems.crud_api.service.VentaServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private VentaServiceImpl ventaServiceImpl;

    @PostMapping
    public ResponseEntity<Venta> saveVenta(@RequestBody Venta venta) {
        try {
            Venta savedVenta = ventaServiceImpl.saveVenta(venta);
            return new ResponseEntity<>(savedVenta, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Venta> updateVenta(@PathVariable Long id, @RequestBody Venta venta) {
        Optional<Venta> existingVenta = ventaServiceImpl.getVentaById(id);
        if (existingVenta.isPresent()) {
            venta.setId(id);
            Venta updatedVenta = ventaServiceImpl.updateVenta(venta);
            return new ResponseEntity<>(updatedVenta, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public ResponseEntity<List<Venta>> getAllVentas() {
        List<Venta> ventas = ventaServiceImpl.getAllVentas();
        return new ResponseEntity<>(ventas, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venta> getVentaById(@PathVariable Long id) {
        Optional<Venta> venta = ventaServiceImpl.getVentaById(id);
        return venta.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVenta(@PathVariable Long id) {
        Optional<Venta> venta = ventaServiceImpl.getVentaById(id);
        if (venta.isPresent()) {
            ventaServiceImpl.deleteVenta(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
