package com.ibero.web.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ibero.web.entities.Empleado;
@Repository
public interface IempleadoRepository extends CrudRepository<Empleado, Integer>{

}
