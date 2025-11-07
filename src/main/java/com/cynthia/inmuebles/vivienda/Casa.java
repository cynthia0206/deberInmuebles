package com.cynthia.inmuebles.vivienda;
import com.cynthia.inmuebles.base.InmuebleVivienda;
/*
Autor: Cynthia Cunez
Fecha: 24/10/2026
/*
/**
 * Clase abstracta que representa una casa
 */
public abstract class Casa extends InmuebleVivienda {
    protected int numeroPisos;

    /**
     * Constructor de la clase Casa
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param numeroHabitaciones Número de habitaciones
     * @param numeroBanos Número de baños
     * @param numeroPisos Número de pisos de la casa
     */
    public Casa(int identificadorInmobiliario, int area, String direccion,
                int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
        this.numeroPisos = numeroPisos;
    }
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Número de pisos: " + numeroPisos);
    }
    public int getNumeroPisos() {
        return numeroPisos;
    }
    public void setNumeroPisos(int numeroPisos) {
        this.numeroPisos = numeroPisos;
    }
}