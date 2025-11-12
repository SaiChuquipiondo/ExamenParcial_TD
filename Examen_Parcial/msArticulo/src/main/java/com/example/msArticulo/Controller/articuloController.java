package com.example.msArticulo.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.msArticulo.Service.articuloService;
import com.example.msArticulo.config.ApiRoutes;
import com.example.msArticulo.entity.Articulo;

@RestController
public class articuloController {
    @Autowired
    private articuloService articuloService;

    private final Logger logger = LoggerFactory.getLogger(articuloController.class);

    @PostMapping(ApiRoutes.articulo.CREATE)
    public ResponseEntity<?> crearArticulo(@RequestBody Articulo articulo) {
        try {
            Articulo nuevoArticulo = articuloService.saveArticulo(articulo);
            logger.info("Articulo creado exitosamente con ID {}", nuevoArticulo.getIdArticulo());
            return ResponseEntity.ok(nuevoArticulo);
        } catch (Exception e) {
            logger.error("Error al crear articulo: {}", e.getMessage(), e);
            return ResponseEntity.internalServerError().body("Error al crear articulo");
        }
    }
}
