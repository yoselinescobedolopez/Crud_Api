package com.yoselinsystems.crud_api.service;

import com.yoselinsystems.crud_api.entity.Articulo;
import com.yoselinsystems.crud_api.entity.Person;

import java.util.List;
import java.util.Optional;

public interface ArticuloService {

    Articulo saveArticulo(Articulo articulo);

    Articulo updateArticulo(Articulo articulo);

    List<Articulo> getArticulo();

    Optional<Articulo> getArticuloById(Long id);

    void deleteArticulo(Long id);
}
