package com.contador.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

import java.io.File;
import java.util.Scanner;

@SpringBootApplication
public class ContadorApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ContadorApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Ingrese un numero: ");
//		int numero = sc.nextInt();
//		int contador = 1;
//		while (contador <= numero) {
//			System.out.println(contador);
//			contador++;
//		}

		Tarefa tarefa = new Tarefa("assistir aula 1", "João", false);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.writeValue(new File("tarefa.json"), tarefa);
		System.out.println("Tarefa salva em tarefa.json");

		Tarefa tarefaLida = objectMapper.readValue(new File("tarefa.json"), Tarefa.class);
		System.out.println("Tarefa lida do arquivo: " + tarefaLida);

	}
}
