package com.yoselinsystems.crud_api.controller;

import com.yoselinsystems.crud_api.entity.Articulo;
import com.yoselinsystems.crud_api.service.ArticuloServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    @Autowired
    private ArticuloServiceImpl articuloServiceImpl;


    @PostMapping
    public ResponseEntity<Articulo> saveArticulo(@RequestBody Articulo articulo) {
        try {
            Articulo savedArticulo = articuloServiceImpl.saveArticulo(articulo);
            return new ResponseEntity<>(savedArticulo, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


    @PutMapping
    public ResponseEntity<Articulo> updateArticulo(@RequestBody Articulo articulo) {
        try {
            Articulo updatedArticulo = articuloServiceImpl.updateArticulo(articulo);
            return new ResponseEntity<>(updatedArticulo, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


    @GetMapping
    public ResponseEntity<List<Articulo>> getAllArticulos() {
        List<Articulo> articulos = articuloServiceImpl.getArticulo();
        return new ResponseEntity<>(articulos, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Articulo> getById(@PathVariable Long id) {
        Optional<Articulo> articulo = articuloServiceImpl.getArticuloById(id);
        return articulo.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticulo(@PathVariable Long id) {
        Optional<Articulo> articulo = articuloServiceImpl.getArticuloById(id);
        if (articulo.isPresent()) {
            articuloServiceImpl.deleteArticulo(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);  // 204 No Content
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
