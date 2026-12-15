package com.example.demo.entidades;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="clientes")


public class clientes {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    Long idEmpleado;

    @Column(name="nombre", unique = true, length = 40)
    String nombre;

    @Column(name="apellido", length = 40)
    String apellido;

    public clientes() {
    }

    public clientes(String nombre, String apellido, String direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
    }

    @Column(name="direccion", length = 100)
    String direccion;

    // Un cliente puede tener muchos vehiculos
    @OneToMany(mappedBy = "cliente")
    List<vehiculos> vehiculos = new ArrayList<>();

    public List<vehiculos> getVehiculos() {
        return vehiculos;
    }

    public void setVehiculos(List<vehiculos> vehiculos) {
        this.vehiculos = vehiculos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDireccion() {
        return direccion;
    }
    
}
