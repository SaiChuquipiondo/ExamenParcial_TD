package com.example.msMovimiento.config;

public class ApiRoutes {

    public static final String BASE = "/api/v1";

    public static class Movimiento {
        public static final String MOVIMIENTO_BASE = BASE + "/movimiento";
        public static final String UPDATE_ESTADO = MOVIMIENTO_BASE + "/{id}/estado";
    }
}
