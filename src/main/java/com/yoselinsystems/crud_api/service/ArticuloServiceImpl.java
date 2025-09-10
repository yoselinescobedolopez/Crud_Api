package com.yoselinsystems.crud_api.service;

import com.yoselinsystems.crud_api.entity.Articulo;
import com.yoselinsystems.crud_api.entity.Person;
import com.yoselinsystems.crud_api.repository.ArticuloRepository;
import com.yoselinsystems.crud_api.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticuloServiceImpl implements ArticuloService {
    @Autowired
    ArticuloRepository articuloRepository;

    @Override
    public Articulo saveArticulo(Articulo articulo) {
        return articuloRepository.save(articulo);
    }

    @Override
    public Articulo updateArticulo(Articulo articulo) {
        return articuloRepository.save(articulo);
    }

    @Override
    public List<Articulo> getArticulo() {
        return articuloRepository.findAll();
    }

    @Override
    public Optional<Articulo> getArticuloById(Long id) {
        return articuloRepository.findById(id);
    }

    @Override
    public void deleteArticulo(Long id) {
        articuloRepository.deleteById(id);
    }


}
