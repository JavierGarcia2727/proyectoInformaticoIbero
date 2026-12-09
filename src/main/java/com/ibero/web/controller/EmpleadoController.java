package com.ibero.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ibero.web.entities.Empleado;
import com.ibero.web.service.EmpleadoService;

@Controller
@RequestMapping("/empleado")
public class EmpleadoController {

	@Autowired
	private EmpleadoService empleServ;

	@GetMapping({ "/", "/listar" })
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

	@GetMapping(value = "/formEditar/{id}")
	public String editForm(@PathVariable Integer id, Model model) {

		Empleado empleado = null;

		if (id > 0) {

			empleado = empleServ.findEmpleadoById(id);

		}

		model.addAttribute("titleForm", "Editar Registro");
		model.addAttribute("Empleado", empleado);

		return "form";
	}

	@GetMapping(value = "/deleteById/{id}")
	public String deleteEmployee(@PathVariable Integer id) {
		if (id > 0) {

			System.out.println("======================================== xd "+id);
			empleServ.deleteById(id);
			
		

		}
		return "redirect:/empleado/listar";
	}
}
