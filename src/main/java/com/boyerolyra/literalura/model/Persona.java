package com.boyerolyra.literalura.model;

public abstract class Persona {

    protected String nombre;
    protected Integer nacimiento;
    protected Integer muerte;

    public Persona(String nombre, Integer nacimiento, Integer muerte) {
        this.nombre = nombre;
        this.nacimiento = nacimiento;
        this.muerte = muerte;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getNacimiento() {
        return nacimiento;
    }

    public Integer getMuerte() {
        return muerte;
    }
}
