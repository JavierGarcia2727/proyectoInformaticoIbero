package com.ibero.web.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ibero.web.entities.Empleado;


public interface EmpleadoService {
	
	public List<Empleado> findAll();

}
