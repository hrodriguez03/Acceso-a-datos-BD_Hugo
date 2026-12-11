package com.example.demo.repositorios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entidades.clientes;

@Repository
public interface clientesRepositorio extends JpaRepository<clientes,Long> {
    

}