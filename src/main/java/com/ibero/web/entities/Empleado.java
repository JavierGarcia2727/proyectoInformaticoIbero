package com.ibero.web.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "employee")
public class Empleado {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nombre;
	private String apePaterno;
	private String apeMaterno;
	private String nomCompleto;
	// private LocalDate fechaNacimiento;
//	private LocalDateTime fechaRegistro;
	private String tDocumento;
	private String nDocumento;
	private String foto;

	@PrePersist
	@PreUpdate
	public void prepersiste() {
		
		this.nomCompleto = this.apePaterno + " " + this.apeMaterno;
	}
	
	
	public Empleado() {

	}

	public Empleado(Integer id, String nombre, String apePaterno, String apeMaterno, String nomCompleto,
			String tDocumento, String nDocumento, String foto) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.apePaterno = apePaterno;
		this.apeMaterno = apeMaterno;
		this.nomCompleto = nomCompleto;
		this.tDocumento = tDocumento;
		this.nDocumento = nDocumento;
		this.foto = foto;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApePaterno() {
		return apePaterno;
	}

	public void setApePaterno(String apePaterno) {
		this.apePaterno = apePaterno;
	}

	public String getApeMaterno() {
		return apeMaterno;
	}

	public void setApeMaterno(String apeMaterno) {
		this.apeMaterno = apeMaterno;
	}

	public String getNomCompleto() {
		return nomCompleto;
	}

	public void setNomCompleto(String nomCompleto) {
		this.nomCompleto = nomCompleto;
	}

	public String gettDocumento() {
		return tDocumento;
	}

	public void settDocumento(String tDocumento) {
		this.tDocumento = tDocumento;
	}

	public String getnDocumento() {
		return nDocumento;
	}

	public void setnDocumento(String nDocumento) {
		this.nDocumento = nDocumento;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

}
