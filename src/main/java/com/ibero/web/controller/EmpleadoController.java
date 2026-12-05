package com.ibero.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ibero.web.entities.Empleado;
import com.ibero.web.service.EmpleadoService;

@Controller
@RequestMapping("/empleado")
public class EmpleadoController {
	
	
	@Autowired
	private EmpleadoService empleServ;
	
	@GetMapping(value = "/listar")
	public String showList(Model model) {
		
		model.addAttribute("empleado", empleServ.findAll());
		
		return "all";
	}
	
	@GetMapping(value = "/form")
	public String showForm(Model model) {
		
		model.addAttribute("titleForm", "Formulario de Registro");
		model.addAttribute("Empleado", new Empleado());
		
		return "form";
	}
	
	@PostMapping(value = "/form")
	public String guardarEmpleado(@ModelAttribute Empleado empleado) {
		
		empleServ.regEmpleado(empleado);
		
		return "redirect:/empleado/listar";
	}
	
	
}
