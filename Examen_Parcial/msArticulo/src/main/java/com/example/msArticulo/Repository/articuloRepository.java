package com.example.msArticulo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.msArticulo.entity.Articulo;

@Repository
public interface articuloRepository extends JpaRepository<Articulo, Integer> {

}
