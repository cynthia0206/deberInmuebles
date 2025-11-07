package com.cynthia.inmuebles.vivienda;
/*
Autor: Cynthia Cunez
Fecha: 24/10/2026
/*
/**
 * Clase que representa un apartamento de estudio apartaestudio
 */
public class Apartaestudio extends Departamento {
    private static final double VALOR_POR_METRO = 200.0;

    /**
     * Constructor de la clase Apartaestudio
     * Los apartaestudios tienen solo una habitación por definición
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param numeroBanos Número de baños
     * @param valorAdministracion Valor mensual de administración
     */
    public Apartaestudio(int identificadorInmobiliario, int area, String direccion,
                         int numeroBanos, double valorAdministracion) {
        super(identificadorInmobiliario, area, direccion, 1, numeroBanos, valorAdministracion);
    }

    @Override
    public double calcularValor() {
        return area * VALOR_POR_METRO;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== APARTAESTUDIO ===");
        super.mostrarInformacion();
        System.out.println();
    }
}