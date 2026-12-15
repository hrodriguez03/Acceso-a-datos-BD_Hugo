package com.example.demo.repositorios;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entidades.clientes;
import com.example.demo.entidades.vehiculos;

@Repository
public interface vehiculosRepositorio extends JpaRepository<vehiculos,Long> {

    // Busca un vehiculo por su matricula (es unica)
    Optional<vehiculos> findByMatricula(String matricula);

    // Todos los vehiculos de una marca
    List<vehiculos> findByMarca(String marca);

    // Todos los vehiculos de un cliente
    List<vehiculos> findByCliente(clientes cliente);

    // Vehiculos de un cliente buscando por el nombre del cliente
    List<vehiculos> findByClienteNombre(String nombre);

    // Cuantos vehiculos hay de una marca
    long countByMarca(String marca);

}
