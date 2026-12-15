package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.demo.entidades.clientes;
import com.example.demo.entidades.vehiculos;
import com.example.demo.repositorios.clientesRepositorio;
import com.example.demo.repositorios.vehiculosRepositorio;


@SpringBootApplication
public class DemoApplication implements CommandLineRunner {
	@Autowired
	private clientesRepositorio clienteRepositorio;

	@Autowired
	private vehiculosRepositorio vehiculoRepositorio;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
		funcionPruebas1();
		funcionPruebas2();
	}

	public void funcionPruebas1() {

		// ESCRITURA EN BBDD: CLIENTES
		clientes cl1 = new clientes("Pepe", "Ascaso", "Mi casa");
		clientes cl2 = new clientes("Juan", "Alberto", "Su casa");
		clientes cl3 = new clientes("Lucia", "Garcia", "Calle Mayor 5, Huesca");
		clientes cl4 = new clientes("Marta", "Lopez", "Avenida Pirineos 12, Huesca");
		clientes cl5 = new clientes("Carlos", "Garcia", "Plaza Navarra 3, Zaragoza");

		// uno a uno
		clienteRepositorio.save(cl1);
		clienteRepositorio.save(cl2);

		// juntos
		clienteRepositorio.saveAll(List.of(cl3, cl4, cl5));

		// ESCRITURA EN BBDD: VEHICULOS (cada uno con su cliente)
		vehiculos v1 = new vehiculos("1234ABC", "Seat", "Ibiza");
		v1.setCliente(cl1);
		vehiculos v2 = new vehiculos("5678DEF", "Renault", "Clio");
		v2.setCliente(cl1);
		vehiculos v3 = new vehiculos("9012GHI", "Toyota", "Corolla");
		v3.setCliente(cl2);
		vehiculos v4 = new vehiculos("3456JKL", "Seat", "Leon");
		v4.setCliente(cl3);
		vehiculos v5 = new vehiculos("7890MNO", "Ford", "Focus");
		v5.setCliente(cl4);
		vehiculos v6 = new vehiculos("1122PQR", "Toyota", "Yaris");
		v6.setCliente(cl4);
		vehiculos v7 = new vehiculos("3344STU", "Seat", "Arona");
		v7.setCliente(cl4);
		vehiculos v8 = new vehiculos("5566VWX", "Ford", "Fiesta");
		v8.setCliente(cl5);

		vehiculoRepositorio.saveAll(List.of(v1, v2, v3, v4, v5, v6, v7, v8));
	}

	public void funcionPruebas2() {

		// LECTURAS DE BASE DE DATOS
		System.out.println("\n===== CONSULTAS =====");

		// Por id
		Optional<clientes> optionalClient = clienteRepositorio.findById(1L);
		optionalClient.ifPresent(c -> System.out.println("Cliente con id 1: " + c.getNombre() + " " + c.getApellido()));

		// Todos los clientes ordenados por nombre
		System.out.println("\nTodos los clientes:");
		for (clientes c : clienteRepositorio.findAllByOrderByNombreAsc()) {
			System.out.println(" - " + c.getNombre() + " " + c.getApellido() + " (" + c.getDireccion() + ")");
		}

		// Por apellido
		System.out.println("\nClientes con apellido Garcia:");
		for (clientes c : clienteRepositorio.findByApellido("Garcia")) {
			System.out.println(" - " + c.getNombre() + " " + c.getApellido());
		}

		// Direccion que contiene un texto
		System.out.println("\nClientes que viven en Huesca:");
		for (clientes c : clienteRepositorio.findByDireccionContaining("Huesca")) {
			System.out.println(" - " + c.getNombre() + " -> " + c.getDireccion());
		}

		// Vehiculos de un cliente
		System.out.println("\nVehiculos de Marta:");
		for (vehiculos v : vehiculoRepositorio.findByClienteNombre("Marta")) {
			System.out.println(" - " + v.getMatricula() + " " + v.getMarca() + " " + v.getModelo());
		}

		// Vehiculos de una marca y quien es su dueño
		System.out.println("\nVehiculos Seat:");
		for (vehiculos v : vehiculoRepositorio.findByMarca("Seat")) {
			System.out.println(" - " + v.getMatricula() + " " + v.getModelo() + " (de " + v.getCliente().getNombre() + ")");
		}
		System.out.println("Total de Toyota: " + vehiculoRepositorio.countByMarca("Toyota"));

		// Buscar un vehiculo por matricula
		vehiculoRepositorio.findByMatricula("9012GHI").ifPresent(v ->
				System.out.println("\nEl coche 9012GHI es de " + v.getCliente().getNombre()));

		// Consulta con @Query: clientes que tienen algun Ford
		System.out.println("\nClientes que tienen un Ford:");
		for (clientes c : clienteRepositorio.clientesConVehiculoDeMarca("Ford")) {
			System.out.println(" - " + c.getNombre() + " " + c.getApellido());
		}
	}

}
