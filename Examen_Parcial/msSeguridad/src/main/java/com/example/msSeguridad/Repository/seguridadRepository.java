package com.example.msSeguridad.Repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.msSeguridad.entity.seguridad;

@Repository
public interface seguridadRepository extends MongoRepository<seguridad, String> {
    Optional<seguridad> findByCodigo(int codigo);

    Optional<seguridad> findByUsuarioAndClave(String usuario, String clave);

}
