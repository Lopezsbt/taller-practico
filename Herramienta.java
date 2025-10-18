package com.taller.models;

public class Herramienta {
	
	private String nombre;
	private String id;
	private int horaDeUso;
	private Estado Estado;
	
	public Herramienta(String nombre, String id, int horaDeUso, com.taller.models.Estado estado) {
		super();
		this.nombre = nombre;
		this.id = id;
		this.horaDeUso = horaDeUso;
		Estado = estado;
	}
	
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public int getHoraDeUso() {
		return horaDeUso;
	}
	public void setHoraDeUso(int horaDeUso) {
		this.horaDeUso = horaDeUso;
	}
	public Estado getEstado() {
		return Estado;
	}
	public void setEstado(Estado estado) {
		Estado = estado;
	}
	
	
	
}
