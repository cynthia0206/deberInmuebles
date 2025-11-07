package com.cynthia.inmuebles.base;
/*
Autor: Cynthia Cunez
Fecha: 22/10/2026
/*
/**
 * Clase abstracta que representa un inmueble
 */
public abstract class Inmueble {
    protected int identificadorInmobiliario;
    protected int area;
    protected String direccion;

    /**
     * Constructor de la clase Inmueble
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Area del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     */
    public Inmueble(int identificadorInmobiliario, int area, String direccion) {
        this.identificadorInmobiliario = identificadorInmobiliario;
        this.area = area;
        this.direccion = direccion;
    }

    /**
     * Método abstracto para calcular el valor del inmueble
     */
    public abstract double calcularValor();

    /**
     * información básica del inmueble
     */
    public void mostrarInformacion() {
        System.out.println("Identificador: " + identificadorInmobiliario);
        System.out.println("Área: " + area + " m²");
        System.out.println("Dirección: " + direccion);
        System.out.println("Valor: $" + String.format("%.2f", calcularValor()));
    }

    public int getIdentificadorInmobiliario()
    {
        return identificadorInmobiliario;
    }
    public int getArea()
    {
        return area;
    }
    public String getDireccion()
    {
        return direccion;
    }
    public void setIdentificadorInmobiliario(int identificadorInmobiliario) {
        this.identificadorInmobiliario = identificadorInmobiliario;
    }
    public void setArea(int area)
    {
        this.area = area;
    }

    public void setDireccion(String direccion)
    {
        this.direccion = direccion;
    }
}