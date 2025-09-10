package com.yoselinsystems.crud_api.controller;

import com.yoselinsystems.crud_api.entity.Empleado;
import com.yoselinsystems.crud_api.service.EmpleadoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/empleados")  // Ruta base para los endpoints
public class EmpleadoController {

    @Autowired
    private EmpleadoServiceImpl empleadoServiceImpl;

    // Crear un nuevo empleado
    @PostMapping
    public ResponseEntity<Empleado> saveEmpleado(@RequestBody Empleado empleado) {
        try {
            Empleado savedEmpleado = empleadoServiceImpl.saveEmpleado(empleado);
            return new ResponseEntity<>(savedEmpleado, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Actualizar un empleado existente
    @PutMapping
    public ResponseEntity<Empleado> updateEmpleado(@RequestBody Empleado empleado) {
        try {
            Empleado updatedEmpleado = empleadoServiceImpl.updateEmpleado(empleado);
            return new ResponseEntity<>(updatedEmpleado, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Obtener todos los empleados
    @GetMapping
    public ResponseEntity<List<Empleado>> getAllEmpleados() {
        List<Empleado> empleados = empleadoServiceImpl.getEmpleado();
        return new ResponseEntity<>(empleados, HttpStatus.OK);
    }

    // Obtener empleado por ID
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> getEmpleadoById(@PathVariable Long id) {
        Optional<Empleado> empleado = empleadoServiceImpl.getEmpleadoById(id);
        return empleado.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Eliminar empleado por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmpleado(@PathVariable Long id) {
        Optional<Empleado> empleado = empleadoServiceImpl.getEmpleadoById(id);
        if (empleado.isPresent()) {
            empleadoServiceImpl.deleteEmpleado(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
