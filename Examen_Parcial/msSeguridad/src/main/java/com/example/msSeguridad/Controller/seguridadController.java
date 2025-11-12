package com.example.msSeguridad.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.msSeguridad.Service.seguridadService;
import com.example.msSeguridad.config.ApiRoutes;
import com.example.msSeguridad.entity.seguridad;

@RestController
public class seguridadController {

    @Autowired
    private seguridadService seguridadService;

    private static final Logger logger = LoggerFactory.getLogger(seguridadController.class);

    @PostMapping(ApiRoutes.Seguridad.CREATE)
    public ResponseEntity<?> createSeguridad(@RequestBody seguridad nuevaSeguridad) {
        try {
            seguridad createdSeguridad = seguridadService.guardarUsuario(nuevaSeguridad);
            logger.info("Seguridad creada exitosamente con ID {}", createdSeguridad.getId());
            return ResponseEntity.ok(createdSeguridad);
        } catch (Exception e) {
            logger.error("Error al crear la seguridad: {}", e.getMessage());
            return ResponseEntity.status(500).body("Error interno del servidor");
        }
    }

    @PostMapping(ApiRoutes.Seguridad.LOGIN)
    public ResponseEntity<?> login(@RequestBody seguridad datosLogin) {
        seguridad seguridad = seguridadService.autenticarUsuario(
                datosLogin.getUsuario(),
                datosLogin.getClave());

        if (seguridad != null) {
            return ResponseEntity.ok("Sesión iniciada correctamente. Bienvenido " + seguridad.getNombre());
        } else {
            return ResponseEntity.status(401).body("Credenciales incorrectas");
        }
    }

}
