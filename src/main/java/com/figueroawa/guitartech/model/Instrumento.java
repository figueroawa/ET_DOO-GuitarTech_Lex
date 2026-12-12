package com.figueroawa.guitartech.model;

public abstract class Instrumento {
    private int id;
    private String codigo;
    private String marca;
    private String modelo;
    private String estadoTrabajo;
    private String condicion;
    private int diasEnTaller;
    private int tarifaBase;

    // Constructor con ID
    public Instrumento(int id, String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase) {
        this.id = id;
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.estadoTrabajo = estadoTrabajo;
        this.condicion = condicion;
        this.diasEnTaller = diasEnTaller;
        this.tarifaBase = tarifaBase;
    }

    // Constructor sin ID
    public Instrumento(String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.estadoTrabajo = estadoTrabajo;
        this.condicion = condicion;
        this.diasEnTaller = diasEnTaller;
        this.tarifaBase = tarifaBase;
    }

    abstract public int calcularCostoServicio();

    abstract public String getTipo();

    public int getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getEstadoTrabajo() {
        return estadoTrabajo;
    }

    public String getCondicion() {
        return condicion;
    }

    public int getDiasEnTaller() {
        return diasEnTaller;
    }

    public int getTarifaBase() {
        return tarifaBase;
    }

    // Devuelve la tarifa base como un string con "$" al principio
    public String getTarifaBaseSignoPeso() {
        return new String("$" + getTarifaBase());
    }
}
