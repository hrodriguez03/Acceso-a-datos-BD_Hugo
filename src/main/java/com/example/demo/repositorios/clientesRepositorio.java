package com.example.demo.repositorios;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entidades.clientes;

@Repository
public interface clientesRepositorio extends JpaRepository<clientes,Long> {

    // Busca un cliente por su nombre (es unico)
    Optional<clientes> findByNombre(String nombre);

    // Todos los clientes con ese apellido
    List<clientes> findByApellido(String apellido);

    // Clientes cuya direccion contiene un texto (LIKE %texto%)
    List<clientes> findByDireccionContaining(String texto);

    // Todos los clientes ordenados por nombre
    List<clientes> findAllByOrderByNombreAsc();

    // Clientes que tienen algun vehiculo de una marca concreta
    @Query("SELECT DISTINCT c FROM clientes c JOIN c.vehiculos v WHERE v.marca = :marca")
    List<clientes> clientesConVehiculoDeMarca(@Param("marca") String marca);

}
