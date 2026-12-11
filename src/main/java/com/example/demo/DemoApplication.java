package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.demo.entidades.clientes;
import com.example.demo.repositorios.clientesRepositorio;
import com.mysql.cj.xdevapi.Client;

import jakarta.transaction.Transactional;


@SpringBootApplication
public class DemoApplication implements CommandLineRunner {
	@Autowired
	private clientesRepositorio clienteRepositorio;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
		funcionPruebas1();
	}

	@Transactional
	public void funcionPruebas1() {

		// ESCRITURA EN BBDD
		clientes cl1 = new clientes("Pepe", "Ascaso", "Mi casa");
		clientes cl2 = new clientes("Juan", "Alberto", "Su casa");

		// uno a uno
		clienteRepositorio.save(cl1);
		clienteRepositorio.save(cl2);

		// juntos
		clienteRepositorio.saveAll(List.of(cl1, cl2));

		// LECTURAS DE BASE DE DATOS
		Optional<clientes> optionalClient = clienteRepositorio.findById(1L);
	}

}
