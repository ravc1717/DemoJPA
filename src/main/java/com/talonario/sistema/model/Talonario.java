package com.talonario.sistema.model;

public class Talonario {

    private int id;
    private String nombre;
    private String carnet;
    private String carrera;

    public Talonario() {
    }

    public Talonario(int id, String nombre, String carnet, String carrera) {
        this.id = id;
        this.nombre = nombre;
        this.carnet = carnet;
        this.carrera = carrera;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
}