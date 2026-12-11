package com.example.demo.repositorios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entidades.vehiculos;

@Repository
public interface vehiculosRepositorio extends JpaRepository<vehiculos,Long> {


}
