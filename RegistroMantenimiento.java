package com.taller.models;

import java.time.LocalDate;

public class RegistroMantenimiento {
    private String tipo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double costo;

    public RegistroMantenimiento(String tipo) {
        this.tipo = tipo;
        this.fechaInicio = LocalDate.now();
        this.costo = 0;
    }

    
    public void finalizarMantenimiento(LocalDate fechaFin, double costo) {
        this.fechaFin = fechaFin;
        this.costo = costo;
    }

    public String obtenerInformacion() {
        return "Tipo: " + tipo + "\n" +
                "Fecha Inicio: " + fechaInicio + "\n" +
                "Fecha Fin: " + (fechaFin != null ? fechaFin : "En curso") + "\n" +
                "Costo: $" + costo;
    }

    public String getTipo() { return tipo; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public double getCosto() { return costo; }


	public LocalDate getFechaFin() {
		return fechaFin;
	}


	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}


	public void setTipo(String tipo) {
		this.tipo = tipo;
	}


	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}


	public void setCosto(double costo) {
		this.costo = costo;
	}
    
    
}
