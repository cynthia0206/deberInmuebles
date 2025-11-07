package com.cynthia.inmuebles.vivienda;

import com.cynthia.inmuebles.base.InmuebleVivienda;

/**
 * Clase abstracta que representa un departamento
 */
public abstract class Departamento extends InmuebleVivienda {
    protected double valorAdministracion;

    /**
     * Constructor de la clase Departamento
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param numeroHabitaciones Número de habitaciones
     * @param numeroBanos Número de baños
     * @param valorAdministracion Valor mensual de administración
     */
    public Departamento(int identificadorInmobiliario, int area, String direccion,
                        int numeroHabitaciones, int numeroBanos, double valorAdministracion) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
        this.valorAdministracion = valorAdministracion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Valor de administración: $" + String.format("%.2f", valorAdministracion));
    }
    public double getValorAdministracion() {
        return valorAdministracion;
    }
    public void setValorAdministracion(double valorAdministracion) {
        this.valorAdministracion = valorAdministracion;
    }
}