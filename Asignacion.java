package com.taller.models;

import java.time.LocalDate;
import com.taller.utils.CalculadorFechas;

public class Asignacion {
    private String nombreTecnico;
    private String proyecto;
    private LocalDate fechaInicio;
    private LocalDate fechaDevolucionEsperada;
    private double horasReportadas;

    
    public Asignacion(String nombreTecnico, LocalDate fechaInicio, String proyecto) {
        this.nombreTecnico = nombreTecnico;
        this.proyecto = proyecto;
        this.fechaInicio = fechaInicio;
        this.fechaDevolucionEsperada = CalculadorFechas.agregarDias(fechaInicio, 5);
        this.horasReportadas = 0;
    }

    public String obtenerInformacion() {
        return "Técnico: " + nombreTecnico + "\n" +
                "Proyecto: " + proyecto + "\n" +
                "Fecha Inicio: " + fechaInicio + "\n" +
                "Devolución Esperada: " + fechaDevolucionEsperada + "\n" +
                "Horas Reportadas: " + horasReportadas;
    }

    public String getNombreTecnico() { return nombreTecnico; }
    public String getProyecto() { return proyecto; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public double getHorasReportadas() { return horasReportadas; }
    public void setHorasReportadas(double horas) { this.horasReportadas = horas; }

	public LocalDate getFechaDevolucionEsperada() {
		return fechaDevolucionEsperada;
	}

	public void setFechaDevolucionEsperada(LocalDate fechaDevolucionEsperada) {
		this.fechaDevolucionEsperada = fechaDevolucionEsperada;
	}

	public void setNombreTecnico(String nombreTecnico) {
		this.nombreTecnico = nombreTecnico;
	}

	public void setProyecto(String proyecto) {
		this.proyecto = proyecto;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
    
    
}

