package com.figueroawa.guitartech.model;

public class Cliente {
    int id;
    String run;
    String nombre;
    String apellido;
    String teléfono;
    String correo_electronico;
    //CONSTRUCTOR CON ID
    public Cliente(int id, String run, String nombre, String apellido, String teléfono, String correo_electronico  ) {
        this.id = id;
        this.apellido = apellido;
        this.correo_electronico = correo_electronico;
        this.nombre = nombre;
        this.run = run;
        this.teléfono = teléfono;
    }
    //CONSTRUCTOR SIN ID
    public Cliente(String run, String nombre, String apellido, String teléfono, String correo_electronico  ) {
        this.apellido = apellido;
        this.correo_electronico = correo_electronico;
        this.nombre = nombre;
        this.run = run;
        this.teléfono = teléfono;
    }
    public Cliente() {
    }

    public String getRun() {
        return run;
    }

    public void setRun(String run) {
        this.run = run;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTeléfono() {
        return teléfono;
    }

    public void setTeléfono(String teléfono) {
        this.teléfono = teléfono;
    }

    public String getCorreo_electronico() {
        return correo_electronico;
    }

    public void setCorreo_electronico(String correo_electronico) {
        this.correo_electronico = correo_electronico;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
