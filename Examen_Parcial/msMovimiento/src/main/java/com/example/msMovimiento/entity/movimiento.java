package com.example.msMovimiento.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "movimiento")
public class movimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMovimiento")
    private int idMovimiento;

    @Column(name = "idArticulo")
    private int idArticulo;

    @Column(name = "tipoMovimiento")
    private String tipoMovimiento;

    @Column(name = "cantidad")
    private double cantidad;

    @Column(name = "estado")
    private boolean estado;

}
