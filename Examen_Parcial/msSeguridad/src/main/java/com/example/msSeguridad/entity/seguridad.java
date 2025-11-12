package com.example.msSeguridad.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Document(collection = "seguridad")
public class seguridad {

    @Id
    private String id;

    @Indexed(unique = true)
    private int codigo;

    private String usuario;
    private String nombre;
    private String clave;
}
