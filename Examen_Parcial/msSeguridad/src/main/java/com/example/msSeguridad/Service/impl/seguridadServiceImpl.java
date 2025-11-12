package com.example.msSeguridad.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.msSeguridad.Repository.seguridadRepository;
import com.example.msSeguridad.Service.seguridadService;
import com.example.msSeguridad.entity.seguridad;

@Service
public class seguridadServiceImpl implements seguridadService {

    @Autowired
    private seguridadRepository seguridadRepository;

    @Override
    public boolean validarUsuario(int codigo, String clave) {
        return seguridadRepository.findByCodigo(codigo)
                .map(usuario -> usuario.getClave().equals(clave))
                .orElse(false);
    }

    @Override
    public seguridad obtenerUsuario(int codigo) {
        return seguridadRepository.findByCodigo(codigo).orElse(null);
    }

    @Override
    public seguridad guardarUsuario(seguridad usuario) {
        return seguridadRepository.save(usuario);
    }

    @Override
    public seguridad autenticarUsuario(String usuario, String clave) {
        return seguridadRepository.findByUsuarioAndClave(usuario, clave).orElse(null);
    }

}
