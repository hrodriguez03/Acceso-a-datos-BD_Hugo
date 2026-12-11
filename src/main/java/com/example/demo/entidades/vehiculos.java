package com.example.demo.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="vehiculos")


public class vehiculos {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    Long idVehiculo;

    @Column(name="matricula", unique = true, length = 10)
    String matricula;

    @Column(name="marca", length = 40)
    String marca;

    @Column(name="modelo", length = 40)
    String modelo;

    // Muchos vehiculos pertenecen a un solo cliente (clave foranea id_cliente)
    @ManyToOne
    @JoinColumn(name="id_cliente")
    clientes cliente;

    public vehiculos() {
    }

    public vehiculos(String matricula, String marca, String modelo) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setCliente(clientes cliente) {
        this.cliente = cliente;
    }

    public clientes getCliente() {
        return cliente;
    }

}
