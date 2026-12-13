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

    private int clienteId;
    private String clienteRut;
    private String clienteNombre;
    private String clienteApellido;
    private String clienteTelefono;
    private String clienteCorreo;

    // Constructor con ID
    public Instrumento(int id, String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase, int clienteId, String clienteRut, String clienteNombre,
            String clienteApellido, String clienteTelefono, String clienteCorreo) {
        this.id = id;
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.estadoTrabajo = estadoTrabajo;
        this.condicion = condicion;
        this.diasEnTaller = diasEnTaller;
        this.tarifaBase = tarifaBase;
        this.clienteId = clienteId;
        this.clienteRut = clienteRut;
        this.clienteNombre = clienteNombre;
        this.clienteApellido = clienteApellido;
        this.clienteTelefono = clienteTelefono;
        this.clienteCorreo = clienteCorreo;
    }

    // Constructor sin ID
    public Instrumento(String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase, int clienteId, String clienteRut, String clienteNombre,
            String clienteApellido, String clienteTelefono, String clienteCorreo) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.estadoTrabajo = estadoTrabajo;
        this.condicion = condicion;
        this.diasEnTaller = diasEnTaller;
        this.tarifaBase = tarifaBase;
        this.clienteId = clienteId;
        this.clienteRut = clienteRut;
        this.clienteNombre = clienteNombre;
        this.clienteApellido = clienteApellido;
        this.clienteTelefono = clienteTelefono;
        this.clienteCorreo = clienteCorreo;
    }

    abstract public int calcularCostoServicio();

    abstract public String getTipo();

    abstract public String generarDetalle();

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

    public int getClienteId() {
        return clienteId;
    }

    public String getClienteRut() {
        return clienteRut;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public String getClienteApellido() {
        return clienteApellido;
    }

    public String getClienteTelefono() {
        return clienteTelefono;
    }

    public String getClienteCorreo() {
        return clienteCorreo;
    }

    public String getClienteNombreApellido() {
        return clienteNombre + " " + clienteApellido;
    }

    // Métodos adicionales para obtener información desde el TableView
    public String getTarifaBaseSignoPeso() {
        return "$" + getTarifaBase();
    }

    public String getCostoServicio() {
        return new String("$" + calcularCostoServicio());
    }

    public String getDetalle() {
        return generarDetalle();
    }
}
