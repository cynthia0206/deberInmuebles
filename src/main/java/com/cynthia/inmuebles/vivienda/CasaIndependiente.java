package com.cynthia.inmuebles.vivienda;

/**
 * Clase que representa una casa independiente
 */
public class CasaIndependiente extends CasaUrbana {
    private static final double VALOR_POR_METRO = 400.0;

    /**
     * Constructor de la clase CasaIndependiente
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param numeroHabitaciones Número de habitaciones
     * @param numeroBanos Número de baños
     * @param numeroPisos Número de pisos de la casa
     */
    public CasaIndependiente(int identificadorInmobiliario, int area, String direccion,
                             int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
    }

    @Override
    public double calcularValor() {
        return area * VALOR_POR_METRO;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== CASA INDEPENDIENTE ===");
        super.mostrarInformacion();
        System.out.println();
    }
}