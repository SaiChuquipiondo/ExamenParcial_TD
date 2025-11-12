package com.example.msMovimiento.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.msMovimiento.entity.movimiento;

@Repository
public interface movimientoRepository extends JpaRepository<movimiento, Integer> {

}
