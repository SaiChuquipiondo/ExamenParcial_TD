package com.example.msMovimiento.Service;

import com.example.msMovimiento.entity.movimiento;

public interface movimientoService {

    public movimiento actualizarMovimiento(movimiento movimiento);

    public movimiento obtenerMovimientoPorID(int id);
}
