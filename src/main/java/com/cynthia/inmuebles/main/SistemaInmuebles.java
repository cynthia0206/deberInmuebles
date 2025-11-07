package com.cynthia.inmuebles.main;

// Imports para las clases base
import com.cynthia.inmuebles.base.Inmueble;

// Imports para las viviendas
import com.cynthia.inmuebles.vivienda.*;

// Imports para locales comerciales
import com.cynthia.inmuebles.comercial.*;

/**
 * Clase principal para demostrar el funcionamiento del sistema de inmuebles
 */
public class SistemaInmuebles {

    public static void main(String[] args) {

        System.out.println("        SISTEMA DE GESTIÓN DE INMUEBLES");
        System.out.println();

        // Crea ejemplos de cada tipo de inmueble

        // Casa Rural
        CasaRural casaRural = new CasaRural(
                101, 150, "Vereda El Rosal, Km 25 vía Bogotá-La Calera",
                3, 2, 1, 25.5, 2650
        );

        // Casa en Conjunto Cerrado
        CasaConjuntoCerrado casaConjunto = new CasaConjuntoCerrado(
                102, 120, "Conjunto Residencial Los Pinos, Mz 5 Casa 12",
                3, 2, 2, 180000, true, false
        );

        // Casa Independiente
        CasaIndependiente casaIndependiente = new CasaIndependiente(
                103, 180, "Calle 85 # 15-30, Chapinero",
                4, 3, 2
        );

        // Apartaestudio
        Apartaestudio apartaestudio = new Apartaestudio(
                201, 45, "Carrera 13 # 45-67, Edificio Central, Apto 301",
                1, 85000
        );

        // Departamento Familiar
        DepartamentoFamiliar deptoFamiliar = new DepartamentoFamiliar(
                202, 95, "Avenida 68 # 123-45, Torre Norte, Apto 1204",
                3, 2, 120000
        );

        // Local Comercial
        LocalComercial localComercial = new LocalComercial(
                301, 80, "Centro Comercial Santafé, Local 205",
                TipoLocalizacion.INTERNO, "Centro Comercial Santafé"
        );

        // Oficina
        Oficina oficina = new Oficina(
                401, 60, "Carrera 7 # 32-16, Oficina 502",
                TipoLocalizacion.DA_A_LA_CALLE, false
        );

        // Oficina del gobierno
        Oficina oficinaGobierno = new Oficina(
                402, 75, "Carrera 8 # 12-35, Edificio Administrativo",
                TipoLocalizacion.INTERNO, true
        );

        // Mostrar información de todos los inmuebles
        mostrarInformacionInmuebles(
                casaRural, casaConjunto, casaIndependiente,
                apartaestudio, deptoFamiliar,
                localComercial, oficina, oficinaGobierno
        );

        // Mostrar resumen de valores
        mostrarResumenValores(
                casaRural, casaConjunto, casaIndependiente,
                apartaestudio, deptoFamiliar,
                localComercial, oficina, oficinaGobierno
        );
    }

    /**
     * Método para mostrar la información de todos los inmuebles
     */
    public static void mostrarInformacionInmuebles(Inmueble... inmuebles) {
        System.out.println("INFORMACIÓN DETALLADA DE INMUEBLES:");
        for (Inmueble inmueble : inmuebles) {
            inmueble.mostrarInformacion();
        }
    }

    /**
     * Método para mostrar un resumen de valores por tipo de inmueble
     */
    public static void mostrarResumenValores(Inmueble... inmuebles) {
        System.out.println("RESUMEN DE VALORES POR TIPO DE INMUEBLE:");

        double totalCasas = 0;
        double totalDepartamentos = 0;
        double totalLocales = 0;
        double totalGeneral = 0;

        int countCasas = 0;
        int countDepartamentos = 0;
        int countLocales = 0;

        for (Inmueble inmueble : inmuebles) {
            double valor = inmueble.calcularValor();
            totalGeneral += valor;

            if (inmueble instanceof Casa) {
                totalCasas += valor;
                countCasas++;
            } else if (inmueble instanceof Departamento) {
                totalDepartamentos += valor;
                countDepartamentos++;
            } else if (inmueble instanceof Local) {
                totalLocales += valor;
                countLocales++;
            }
        }

        System.out.println("Casas (" + countCasas + "): $" + String.format("%.2f", totalCasas));
        System.out.println("Departamentos (" + countDepartamentos + "): $" + String.format("%.2f", totalDepartamentos));
        System.out.println("Locales (" + countLocales + "): $" + String.format("%.2f", totalLocales));
        System.out.println("TOTAL GENERAL: $" + String.format("%.2f", totalGeneral));
        System.out.println();

    }
}