package com.cynthia.inmuebles.comercial;
/*
Autor: Cynthia Cunez
Fecha: 24/10/2026
/*
/**
 * Clase que representa un local comercial
 */
public class LocalComercial extends Local {
    private static final double VALOR_POR_METRO = 400.0;
    private String centroComercial;

    /**
     * Constructor de la clase LocalComercial
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param localizacion Tipo de localización (interno o da a la calle)
     * @param centroComercial Nombre del centro comercial donde está ubicado
     */
    public LocalComercial(int identificadorInmobiliario, int area, String direccion,
                          TipoLocalizacion localizacion, String centroComercial) {
        super(identificadorInmobiliario, area, direccion, localizacion);
        this.centroComercial = centroComercial;
    }
    @Override
    public double calcularValor() {
        return area * VALOR_POR_METRO;
    }
    @Override
    public void mostrarInformacion() {
        System.out.println("=== LOCAL COMERCIAL ===");
        super.mostrarInformacion();
        System.out.println("Centro comercial: " + centroComercial);
        System.out.println();
    }
    public String getCentroComercial() {
        return centroComercial;
    }
    public void setCentroComercial(String centroComercial) {
        this.centroComercial = centroComercial;
    }
}