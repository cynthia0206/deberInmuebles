package com.cynthia.inmuebles.vivienda;
/**
 * Clase que representa una casa rural
 */
public class CasaRural extends Casa {
    private static final double VALOR_POR_METRO = 200.0;
    private double distanciaCapital; // en kilómetros
    private double altitudSobreNivelMar; // en metros

    /**
     * Constructor de la clase CasaRural
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param numeroHabitaciones Número de habitaciones
     * @param numeroBanos Número de baños
     * @param numeroPisos Número de pisos de la casa
     * @param distanciaCapital Distancia a la capital en kilómetros
     * @param altitudSobreNivelMar Altitud sobre el nivel del mar en metros
     */
    public CasaRural(int identificadorInmobiliario, int area, String direccion,
                     int numeroHabitaciones, int numeroBanos, int numeroPisos,
                     double distanciaCapital, double altitudSobreNivelMar) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        this.distanciaCapital = distanciaCapital;
        this.altitudSobreNivelMar = altitudSobreNivelMar;
    }

    @Override
    public double calcularValor() {
        return area * VALOR_POR_METRO;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("=== CASA RURAL ===");
        super.mostrarInformacion();
        System.out.println("Distancia a la capital: " + distanciaCapital + " km");
        System.out.println("Altitud sobre el nivel del mar: " + altitudSobreNivelMar + " m");
        System.out.println();
    }
    public double getDistanciaCapital() {
        return distanciaCapital;
    }
    public double getAltitudSobreNivelMar() {
        return altitudSobreNivelMar;
    }
    public void setDistanciaCapital(double distanciaCapital) {
        this.distanciaCapital = distanciaCapital;
    }
    public void setAltitudSobreNivelMar(double altitudSobreNivelMar) {
        this.altitudSobreNivelMar = altitudSobreNivelMar;
    }
}