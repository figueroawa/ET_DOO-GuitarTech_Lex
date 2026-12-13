package com.figueroawa.guitartech.model;

public class Cliente {
    private int id;
    private String rut;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correoElectronico;

    //CONSTRUCTOR CON ID
    public Cliente(int id, String rut, String nombre, String apellido, String telefono, String correoElectronico  ) {
        this.id = id;
        this.apellido = apellido;
        this.correoElectronico = correoElectronico;
        this.nombre = nombre;
        this.rut = rut;
        this.telefono = telefono;
    }
    //CONSTRUCTOR SIN ID
    public Cliente(String rut, String nombre, String apellido, String telefono, String correoElectronico) {
        this.apellido = apellido;
        this.correoElectronico = correoElectronico;
        this.nombre = nombre;
        this.rut = rut;
        this.telefono = telefono;
    }
    public Cliente() {
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public int getId() {
        return id;
    }
}
