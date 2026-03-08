package com.boyerolyra.literalura.model;

public class Autor {

    private String nombre;
    private int nacimiento;
    private int fallecimiento;

    public Autor(String nombre, int nacimiento, int fallecimiento) {
        this.nombre = nombre;
        this.nacimiento = nacimiento;
        this.fallecimiento = fallecimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNacimiento() {
        return nacimiento;
    }

    public int getFallecimiento() {
        return fallecimiento;
    }

    public boolean estaVivoEn(int anio){
        return nacimiento <= anio && (fallecimiento == 0 || fallecimiento >= anio);
    }

    @Override
    public String toString() {
        return nombre + " (" + nacimiento + " - " + fallecimiento + ")";
    }
}