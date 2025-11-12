package com.example.msSeguridad.Service;

import com.example.msSeguridad.entity.seguridad;

public interface seguridadService {

    public boolean validarUsuario(int codigo, String clave);

    public seguridad obtenerUsuario(int codigo);

    public seguridad guardarUsuario(seguridad usuario);

    public seguridad autenticarUsuario(String usuario, String clave);

}
