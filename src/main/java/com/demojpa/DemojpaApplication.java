package com.demojpa;

import java.lang.foreign.Linker.Option;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.demojpa.models.Categoria;
import com.demojpa.repository.ICategoriaRepository;

@SpringBootApplication
// extend es herencia
// implements es Abstraccion

public class DemojpaApplication implements CommandLineRunner {
	@Autowired
	private ICategoriaRepository repoCategoria;

	public static void main(String[] args) {
		SpringApplication.run(DemojpaApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		//guardar();
		//buscarPorID();
		modificar();	
	}

	private void testConexion() {
		System.out.println("probando conexion...");

		if (repoCategoria != null) {
			System.out.println("Conexion Exitosa : " + repoCategoria + " Cleans");
		} else {
			System.out.println("error de Conexion GG xd");
		}

	}
	private void guardar(){
		Categoria categoria = new Categoria();
		categoria.setNombre("Trips en la Playa");
		categoria.setDescripcion("Todo tipo de paseos en la playa");
		repoCategoria.save(categoria);
	}

	private void buscarPorID(){
		Optional<Categoria> optional = repoCategoria.findById(1);
		if (optional.isPresent()) {
			System.out.println(optional.get().getNombre());
		} else {
			System.out.println("Categoria no encontrada");
		}
	}

	private void modificar(){
		Optional<Categoria> optional =repoCategoria.findById(1);
		if (optional.isPresent()) {
			Categoria catTemp = new Categoria();
			catTemp = optional.get();
			catTemp.setNombre("Caminatas en el Volcan");
			catTemp.setDescripcion("Exigentes caminatas en ....");
			repoCategoria.save(catTemp);
			System.out.println(optional.get() + " Prueba");
			
		} else {
			System.out.println("Categoria no encontrada");
		}


	}

	private void eliminarPorId(){
		repoCategoria.deleteById(1);
	}

	private void cantidadCategorias(){
		long cantidad = repoCategoria.count();
		System.out.println("Cantidad: " + cantidad);
	}

	private void eliminarTodo(){
		repoCategoria.deleteAll();

	
	}

	private void encontrarPorIds(){
		List<Integer> ids = new LinkedList<Integer>();
		ids.add(1);
		ids.add(3);
		ids.add(6);

	}

	public void buscarTodos(){
		Iterable<Categoria> categoria = repoCategoria.findAll();
		for (Categoria cat : categoria)
			System.out.println(cat.getNombre() + " " + cat.getDescripcion()); 
	}
	 private void existeId(){
		boolean existe = repoCategoria.existsById(4);
		System.out.println("La categoria existe: " + existe);
	 }

	 private List<Categoria> getCategorias(){
		List<Categoria> lista = new LinkedList<Categoria>();

		Categoria cat1 = new Categoria();
		cat1.setNombre("Trips en la playa");
		cat1.setDescripcion("Paseos en la ciudad .....");

			Categoria cat2 = new Categoria();
		cat2.setNombre("Trips en la playa");
		cat2.setDescripcion("Paseos en la ciudad .....");
		
		lista.add(cat1);
		lista.add(cat2);

		return lista;
	 }

}
