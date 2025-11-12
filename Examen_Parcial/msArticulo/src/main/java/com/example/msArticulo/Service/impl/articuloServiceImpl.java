package com.example.msArticulo.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.msArticulo.Repository.articuloRepository;
import com.example.msArticulo.Service.articuloService;
import com.example.msArticulo.entity.Articulo;

@Service("articuloService")
public class articuloServiceImpl implements articuloService {
    @Autowired
    private articuloRepository articuloRepository;

    @Override
    public Articulo saveArticulo(Articulo articulo) {
        return articuloRepository.save(articulo);

    }

}
