package com.example.msMovimiento.Controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.example.msMovimiento.Service.movimientoService;
import com.example.msMovimiento.config.ApiRoutes;
import com.example.msMovimiento.entity.movimiento;

@RestController

public class movimientoController {

    private static final Logger logger = LoggerFactory.getLogger(movimientoController.class);
    @Autowired
    private movimientoService movimientoService;

    public static class EstadoRequest {
        private boolean estado;

        public boolean isEstado() {
            return estado;
        }

        public void setEstado(boolean estado) {
            this.estado = estado;
        }
    }

    @PutMapping(ApiRoutes.Movimiento.UPDATE_ESTADO) // debe resolver a /api/v1/movimiento/{id}/estado
    public ResponseEntity<?> actualizarEstado(@PathVariable int id, @RequestBody EstadoRequest body) {
        try {
            movimiento mov = movimientoService.obtenerMovimientoPorID(id);
            if (mov == null)
                return ResponseEntity.notFound().build();

            mov.setEstado(body.isEstado());
            movimiento actualizado = movimientoService.actualizarMovimiento(mov);
            return ResponseEntity.ok(actualizado);
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body("Error al actualizar estado del movimiento");
        }
    }
}