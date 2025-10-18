package com.taller.utils;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class CalculadorFechas {

    public static LocalDate getFechaActual() {
        return LocalDate.now();
    }

    public static long calcularDiferenciaDias(LocalDate fechaInicio, LocalDate fechaFin) {
        return ChronoUnit.DAYS.between(fechaInicio, fechaFin);
    }

    public static LocalDate agregarDias(LocalDate fecha, long dias) {
        return fecha.plusDays(dias);
    }

    public static boolean esFechaFutura(LocalDate fecha) {
        return fecha.isAfter(LocalDate.now());
    }
}
