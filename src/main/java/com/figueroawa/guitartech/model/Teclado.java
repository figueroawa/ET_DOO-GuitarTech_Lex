package com.figueroawa.guitartech.model;

public class Teclado extends Instrumento {
    private int cantidadTeclas;
    private boolean tieneTeclasPesadas;

    public Teclado(int id, String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase, int clienteId, String clienteRut, String clienteNombre,
            String clienteApellido, String clienteTelefono, String clienteCorreo, int cantidadTeclas,
            boolean tieneTeclasPesadas) {
        super(id, codigo, marca, modelo, estadoTrabajo, condicion, diasEnTaller, tarifaBase, clienteId, clienteRut,
                clienteNombre, clienteApellido, clienteTelefono, clienteCorreo);
        this.cantidadTeclas = cantidadTeclas;
        this.tieneTeclasPesadas = tieneTeclasPesadas;
    }

    public Teclado(String codigo, String marca, String modelo, String estadoTrabajo, String condicion, int diasEnTaller,
            int tarifaBase, int clienteId, String clienteRut, String clienteNombre, String clienteApellido,
            String clienteTelefono, String clienteCorreo, int cantidadTeclas, boolean tieneTeclasPesadas) {
        super(codigo, marca, modelo, estadoTrabajo, condicion, diasEnTaller, tarifaBase, clienteId, clienteRut,
                clienteNombre, clienteApellido, clienteTelefono, clienteCorreo);
        this.cantidadTeclas = cantidadTeclas;
        this.tieneTeclasPesadas = tieneTeclasPesadas;
    }

    @Override
    public int calcularCostoServicio() {
        int costo = getTarifaBase() + (getCantidadTeclas() >= 76 ? 12000 : 8000) + (isTieneTeclasPesadas() ? 3000 : 0);
        return costo;
    }

    @Override
    public String generarDetalle() {
        if (isTieneTeclasPesadas()) {
            return getCantidadTeclas() + " teclas, tiene teclas pesadas";
        } else {
            return getCantidadTeclas() + " teclas, SIN teclas pesadas";
        }
    }

    @Override
    public String getTipo() {
        return "Teclado";
    }

    public int getCantidadTeclas() {
        return cantidadTeclas;
    }

    public boolean isTieneTeclasPesadas() {
        return tieneTeclasPesadas;
    }
}
