package com.ibero.web.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ibero.web.entities.Empleado;
import com.ibero.web.repositories.IempleadoRepository;

@Service
public class EmpleadoIServiceImpl implements EmpleadoService {

	@Autowired
	private IempleadoRepository empleadorepo;

	@Override
	@Transactional(readOnly = true)
	public List<Empleado> findAll() {
		// TODO Auto-generated method stub
		return (List<Empleado>) empleadorepo.findAll();
	}

	@Override
	@Transactional
	public void regEmpleado(Empleado empleado) {
		empleadorepo.save(empleado);

	}

}
