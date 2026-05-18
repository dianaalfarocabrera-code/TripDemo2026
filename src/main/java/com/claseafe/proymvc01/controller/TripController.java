package com.claseafe.proymvc01.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.claseafe.proymvc01.model.Trip;
import com.claseafe.proymvc01.service.ICategoriaService;
import com.claseafe.proymvc01.service.ITripService;

@Controller
@RequestMapping("/trips")
public class TripController {
	
	@Autowired
	private ITripService tripService;
	
	@Autowired
	private ICategoriaService serviceCategorias;
	
	@InitBinder
	public void initBinder(WebDataBinder webDataBinder) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		webDataBinder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat,false));
	}
	
    @GetMapping("/index")
    public String mostrarIndex(Model model) {
    	List<Trip> lista = tripService.buscarTodos();
    	model.addAttribute("trips", lista);
        return "trips/listTrips";
    }
	
	@PostMapping ("/save")
	public String guardar(Trip trip, BindingResult result, RedirectAttributes attributes) {
		
		if (result.hasErrors()) {
			for (ObjectError error: result.getAllErrors()) {
				System.out.println(error.getDefaultMessage());
			}
			return "trips/formTrip";
		}
		tripService.guardar(trip);
		attributes.addFlashAttribute("msg","Registro Guardado");
		return "redirect:/trips/index";
	}
	
	/*@PostMapping ("/save")
	public String guardar(@RequestParam("nombre") String nombre
			,@RequestParam("descripcion")String descripcion
			,@RequestParam("estatus")String estatus, @RequestParam("fecha")String fecha
			,@RequestParam("destacado") int destacado, @RequestParam("costo")double costo
			,@RequestParam("detalles")String detalles) {
				
				System.out.println("Nombre: " + nombre);
				System.out.println("Descripcion: " + descripcion);
				System.out.println("Fecha: " + fecha);
				System.out.println("Costo: " + costo);
				System.out.println("Detalles: " + detalles);
				
		return "trips/listTrips";
	}*/
	
	@GetMapping("/create")
    public String crear(Model model) {
        model.addAttribute("categorias", serviceCategorias.buscarTodos());
        return "trips/formTrip";
	}
	
	@GetMapping ("/delete")
	public String eliminar (@RequestParam("id") int idTrip, Model model) {
		System.out.println("idTrip es: " + idTrip);
		model.addAttribute("id",idTrip);
		return "mensaje";
	}
	
	@GetMapping("/view/{id}")
	public String verDetalle(@PathVariable("id") int idTrip, Model model) {
		
		Trip trip = tripService.buscarPorId(idTrip);
		System.out.println("Trip: " + trip);
		model.addAttribute("trips", trip);
		
		return "detalle";
	}

}
