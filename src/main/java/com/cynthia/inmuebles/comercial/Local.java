package com.cynthia.inmuebles.comercial;

import com.cynthia.inmuebles.base.Inmueble;
/*
Autor: Cynthia Cunez
Fecha: 24/10/2026
/*

/**
 * Clase abstracta que representa un local
 */
public abstract class Local extends Inmueble {
    protected TipoLocalizacion localizacion;

    /**
     * Constructor de la clase Local
     * @param identificadorInmobiliario Identificador único del inmueble
     * @param area Área del inmueble en metros cuadrados
     * @param direccion Dirección del inmueble
     * @param localizacion Tipo de localización (interno o da a la calle)
     */
    public Local(int identificadorInmobiliario, int area, String direccion,
                 TipoLocalizacion localizacion) {
        super(identificadorInmobiliario, area, direccion);
        this.localizacion = localizacion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Localización: " + (localizacion == TipoLocalizacion.INTERNO ?
                "Interno" : "Da a la calle"));
    }
    public TipoLocalizacion getLocalizacion() {
        return localizacion;
    }
    public void setLocalizacion(TipoLocalizacion localizacion) {
        this.localizacion = localizacion;
    }
}