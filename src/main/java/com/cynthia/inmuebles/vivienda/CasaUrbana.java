package com.cynthia.inmuebles.vivienda;

/**
 * Clase abstracta que representa una casa urbana
 */
public abstract class CasaUrbana extends Casa {

    /**
     * Constructor de la clase CasaUrbana
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param numeroHabitaciones Número de habitaciones
     * @param numeroBanos Número de baños
     * @param numeroPisos Número de pisos de la casa
     */
    public CasaUrbana(int identificadorInmobiliario, int area, String direccion,
                      int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
    }
}