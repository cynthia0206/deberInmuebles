package com.cynthia.inmuebles.vivienda;

/**
 * Clase que representa un departamento familiar
 */
public class DepartamentoFamiliar extends Departamento {
    private static final double VALOR_POR_METRO = 300.0;

    /**
     * Constructor de la clase DepartamentoFamiliar
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param numeroHabitaciones Número de habitaciones
     * @param numeroBanos Número de baños
     * @param valorAdministracion Valor mensual de administración
     */
    public DepartamentoFamiliar(int identificadorInmobiliario, int area, String direccion,
                                int numeroHabitaciones, int numeroBanos, double valorAdministracion) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, valorAdministracion);
    }

    @Override
    public double calcularValor() {
        return area * VALOR_POR_METRO;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== DEPARTAMENTO FAMILIAR ===");
        super.mostrarInformacion();
        System.out.println();
    }
}