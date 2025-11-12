package com.example.msSeguridad.config;

public class ApiRoutes {

    private static final String BASE_URL = "/api/auth";

    public static class Seguridad {
        public static final String CREATE = BASE_URL;
        public static final String LOGIN = BASE_URL + "/login";

    }
}
