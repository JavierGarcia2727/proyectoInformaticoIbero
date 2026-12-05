package com.ibero.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ibero.web.service.EmpleadoService;

@Controller
@RequestMapping("/empleado")
public class EmpleadoController {
	
	
	@Autowired
	private EmpleadoService empleServ;
	
	@GetMapping("/listar")
	public String showList(Model model) {
		
		model.addAttribute("Empleado", empleServ.findAll());
		
		return "all";
	}
	

}
