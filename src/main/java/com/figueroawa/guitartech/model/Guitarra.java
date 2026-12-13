package com.figueroawa.guitartech.model;

public class Guitarra extends Instrumento {
    private int cantidadCuerdas;
    private boolean requiereCambioCuerdas;

    public Guitarra(int id, String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase, int clienteId, String clienteRut, String clienteNombre,
            String clienteApellido, String clienteTelefono, String clienteCorreo, int cantidadCuerdas,
            boolean requiereCambioCuerdas) {
        super(id, codigo, marca, modelo, estadoTrabajo, condicion, diasEnTaller, tarifaBase, clienteId, clienteRut,
                clienteNombre, clienteApellido, clienteTelefono, clienteCorreo);
        this.cantidadCuerdas = cantidadCuerdas;
        this.requiereCambioCuerdas = requiereCambioCuerdas;
    }

    public Guitarra(String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase, int clienteId, String clienteRut, String clienteNombre,
            String clienteApellido, String clienteTelefono, String clienteCorreo, int cantidadCuerdas,
            boolean requiereCambioCuerdas) {
        super(codigo, marca, modelo, estadoTrabajo, condicion, diasEnTaller, tarifaBase, clienteId, clienteRut,
                clienteNombre, clienteApellido, clienteTelefono, clienteCorreo);
        this.cantidadCuerdas = cantidadCuerdas;
        this.requiereCambioCuerdas = requiereCambioCuerdas;
    }

    @Override
    public int calcularCostoServicio() {
        int costo = getTarifaBase() + (getCantidadCuerdas() * 1500) + (isRequiereCambioCuerdas() ? 5000 : 0);
        return costo;
    }

    @Override
    public String generarDetalle() {
        if (isRequiereCambioCuerdas()) {
            return getCantidadCuerdas() + " cuerdas, requiere cambio de cuerdas";
        } else {
            return getCantidadCuerdas() + " cuerdas, NO requiere cambio de cuerdas";
        }
    }

    @Override
    public String getTipo() {
        return "Guitarra";
    }

    public int getCantidadCuerdas() {
        return cantidadCuerdas;
    }

    public boolean isRequiereCambioCuerdas() {
        return requiereCambioCuerdas;
    }
}