package com.cynthia.inmuebles.comercial;
/*
Autor: Cynthia Cunez
Fecha: 24/10/2026
/*
/**
 * Clase que representa una oficina
 */
public class Oficina extends Local {
    private static final double VALOR_POR_METRO = 450.0;
    private boolean esDelGobierno;

    /**
     * Constructor de la clase Oficina
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param localizacion Tipo de localización interno o da a la calle
     * @param esDelGobierno Indica si es una oficina del gobierno
     */
    public Oficina(int identificadorInmobiliario, int area, String direccion,
                   TipoLocalizacion localizacion, boolean esDelGobierno) {
        super(identificadorInmobiliario, area, direccion, localizacion);
        this.esDelGobierno = esDelGobierno;
    }

    @Override
    public double calcularValor() {
        return area * VALOR_POR_METRO;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== OFICINA ===");
        super.mostrarInformacion();
        System.out.println("Es del gobierno: " + (esDelGobierno ? "Sí" : "No"));
        System.out.println();
    }
    public boolean isEsDelGobierno() {
        return esDelGobierno;
    }
    public void setEsDelGobierno(boolean esDelGobierno) {
        this.esDelGobierno = esDelGobierno;
    }
}