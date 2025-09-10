package com.yoselinsystems.crud_api.controller;

import com.yoselinsystems.crud_api.entity.Proveedor;
import com.yoselinsystems.crud_api.service.ProveedorServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    @Autowired
    private ProveedorServiceImpl proveedorServiceImpl;

    // Crear proveedor
    @PostMapping
    public ResponseEntity<Proveedor> saveProveedor(@RequestBody Proveedor proveedor) {
        try {
            Proveedor savedProveedor = proveedorServiceImpl.saveProveedor(proveedor);
            return new ResponseEntity<>(savedProveedor, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Actualizar proveedor
    @PutMapping
    public ResponseEntity<Proveedor> updateProveedor(@RequestBody Proveedor proveedor) {
        try {
            Proveedor updatedProveedor = proveedorServiceImpl.updateProveedor(proveedor);
            return new ResponseEntity<>(updatedProveedor, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Obtener todos los proveedores
    @GetMapping
    public ResponseEntity<List<Proveedor>> getAllProveedores() {
        List<Proveedor> proveedores = proveedorServiceImpl.getProveedor();
        return new ResponseEntity<>(proveedores, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Proveedor> getById(@PathVariable Long id) {
        Optional<Proveedor> proveedor = proveedorServiceImpl.getProveedorById(id);
        return proveedor.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProveedor(@PathVariable Long id) {
        Optional<Proveedor> proveedor = proveedorServiceImpl.getProveedorById(id);
        if (proveedor.isPresent()) {
            proveedorServiceImpl.deleteProveedor(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
