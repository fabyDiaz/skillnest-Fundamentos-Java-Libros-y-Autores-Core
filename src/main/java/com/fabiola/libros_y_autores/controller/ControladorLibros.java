package com.fabiola.libros_y_autores.controller;

import java.util.HashMap;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorLibros {

    private static HashMap<String, String> listaLibros = new HashMap<String, String>();

    public ControladorLibros() {
		listaLibros.put("Odisea", "Homero");	
		listaLibros.put("Don Quijote de la Mancha", "Miguel de Cervantes");
		listaLibros.put("El Código Da Vinci", "Dan Brown");		
		listaLibros.put("Alicia en el país de las maravillas", "Lewis Carroll");
		listaLibros.put("El Hobbit", "J.R.R. Tolkien");	
		listaLibros.put("El alquimista", "Paulo Coelho");	
	}

	/**
	 * obtenerTodosLosLibros(): Método que responde a la ruta /libros y retorna un JSP llamado libros.
	 * jsp para cargar todos los libros dentro de la lista.
	 */
	@GetMapping("/libros")
	public String obtenerTodosLosLibros(Model model){
		model.addAttribute("listaLibros", listaLibros);
		System.out.println(listaLibros.toString());
		return "libros.jsp";
	}
	/**
	 * ObtenerInformacionDeLibro(): Método que responde a la ruta /libros/{nombre} 
	 * y retorna la información de un libro en específico, devuelve el nombre del libro 
	 * y su autor al JSP llamado detalleLibro.jsp.. En caso de que el libro no exista en la 
	 * lista devolver un mensaje como el siguiente:  «El libro no se encuentra en nuestra lista.
	 * @param model
	 * @param nombre
	 * @return
	 */
	@GetMapping("/libros/{nombre}")
	public String obtenerInformacionDeLibro(@PathVariable("nombre") String nombre, Model model){
		 if(listaLibros.containsKey(nombre)){
            model.addAttribute("nombreLibro",nombre);
            model.addAttribute("nombreAutor", listaLibros.get(nombre));
        }else{
            model.addAttribute("mensaje", "El libro no se encuentra en nuestra lista");
        }
		return "detalleLibro.jsp";
	}
	/**
	 * formularioLibro(): Método que responde a la ruta /libros/formulario y retorna un JSP llamado 
	 * formularioLibros.jsp para cargar un formulario para poder dar de alta un nuevo libro y su 
	 * respectivo autor.
	 * @param model
	 * @return
	 */
	@GetMapping("/libros/formulario")
	public String formularioLibro(){
		return "formularioLibro.jsp";
	}

	/**
	 * procesaLibro(): Método que responde a la ruta /procesa/libro y se encarga de recibir los parámetros 
	 * del formulario para agregarlos a la lista de libros. Recibe únicamente dos parámetros: nombreLibro y
	 *  nombreAutor. Tras agregar el libro con su autor a la lista se redirecciona a la ruta de /libros.
	 * @return
	 */
	@PostMapping("/procesa/libro")
	public String procesaLibro(@RequestParam String nombreLibro, @RequestParam String nombreAutor, Model model){
		listaLibros.put(nombreLibro, nombreAutor);
		return "redirect:/libros";
	}

}
