package com.cynthia.inmuebles.vivienda;
/*
Autor: Cynthia Cunez
Fecha: 24/10/2026
/*
/**
 * Clase que representa una casa en conjunto cerrado
 */
public class CasaConjuntoCerrado extends CasaUrbana {
    private static final double VALOR_POR_METRO = 350.0;
    private double valorAdministracion;
    private boolean tienePiscina;
    private boolean tieneCamposDeportivos;

    /**
     * Constructor de la clase CasaConjuntoCerrado
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param numeroHabitaciones Número de habitaciones
     * @param numeroBanos Número de baños
     * @param numeroPisos Número de pisos de la casa
     * @param valorAdministracion Valor mensual de administración
     * @param tienePiscina Si incluye piscina
     * @param tieneCamposDeportivos Si incluye campos deportivos
     */
    public CasaConjuntoCerrado(int identificadorInmobiliario, int area, String direccion,
                               int numeroHabitaciones, int numeroBanos, int numeroPisos,
                               double valorAdministracion, boolean tienePiscina, boolean
                                       tieneCamposDeportivos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        this.valorAdministracion = valorAdministracion;
        this.tienePiscina = tienePiscina;
        this.tieneCamposDeportivos = tieneCamposDeportivos;
    }

    @Override
    public double calcularValor() {
        return area * VALOR_POR_METRO;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== CASA EN CONJUNTO CERRADO ===");
        super.mostrarInformacion();
        System.out.println("Valor de administración: $" + String.format("%.2f", valorAdministracion));
        System.out.println("Tiene piscina: " + (tienePiscina ? "Sí" : "No"));
        System.out.println("Tiene campos deportivos: " + (tieneCamposDeportivos ? "Sí" : "No"));
        System.out.println();
    }
    public double getValorAdministracion() {
        return valorAdministracion;
    }

    public boolean isTienePiscina() {
        return tienePiscina;
    }

    public boolean isTieneCamposDeportivos() {
        return tieneCamposDeportivos;
    }

    public void setValorAdministracion(double valorAdministracion) {
        this.valorAdministracion = valorAdministracion;
    }

    public void setTienePiscina(boolean tienePiscina) {
        this.tienePiscina = tienePiscina;
    }

    public void setTieneCamposDeportivos(boolean tieneCamposDeportivos) {
        this.tieneCamposDeportivos = tieneCamposDeportivos;
    }
}