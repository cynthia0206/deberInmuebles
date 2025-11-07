package com.cynthia.inmuebles.base;
/*
Autor: Cynthia Cunez
Fecha: 22/10/2026
/*
 * Clase abstracta que representa un inmueble para vivienda
 */
public abstract class InmuebleVivienda extends Inmueble {
    protected int numeroHabitaciones;
    protected int numeroBanos;

    /**
     * Constructor de la clase InmuebleVivienda
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param numeroHabitaciones Número de habitaciones
     * @param numeroBanos Número de baños
     */
    public InmuebleVivienda(int identificadorInmobiliario, int area, String direccion,
                            int numeroHabitaciones, int numeroBanos)
    {
        super(identificadorInmobiliario, area, direccion);
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBanos = numeroBanos;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Número de habitaciones: " + numeroHabitaciones);
        System.out.println("Número de baños: " + numeroBanos);
    }
    public int getNumeroHabitaciones()
    {
        return numeroHabitaciones;
    }

    public int getNumeroBanos()
    {
        return numeroBanos;
    }
    public void setNumeroHabitaciones(int numeroHabitaciones)
    {
        this.numeroHabitaciones = numeroHabitaciones;
    }

    public void setNumeroBanos(int numeroBanos)
    {
        this.numeroBanos = numeroBanos;
    }
}