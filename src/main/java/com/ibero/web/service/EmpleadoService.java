package com.ibero.web.service;

import java.util.List;

import com.ibero.web.entities.Empleado;

public interface EmpleadoService {

	public List<Empleado> findAll();

	public void regEmpleado(Empleado empleado);
	public Empleado findEmpleadoById(Integer id);
	
	public void deleteById(Integer id);

}
