package com.example.msMovimiento.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.msMovimiento.Service.movimientoService;
import com.example.msMovimiento.entity.movimiento;
import com.example.msMovimiento.Repository.movimientoRepository;

@Service
public class movimientoServiceImpl implements movimientoService {
    @Autowired
    private movimientoRepository movimientoRepository;

    @Override
    public movimiento actualizarMovimiento(movimiento movimiento) {
        return movimientoRepository.save(movimiento);

    }

    @Override
    public movimiento obtenerMovimientoPorID(int id) {
        return movimientoRepository.findById(id).orElse(null);
    }

}
