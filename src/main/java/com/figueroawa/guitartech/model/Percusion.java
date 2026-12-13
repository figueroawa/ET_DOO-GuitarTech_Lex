package com.figueroawa.guitartech.model;

public class Percusion extends Instrumento {
    private String tipoPercusion;
    private double diametroCm;

    public Percusion(int id, String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase, int clienteId, String clienteRut, String clienteNombre,
            String clienteApellido, String clienteTelefono, String clienteCorreo, String tipoPercusion,
            double diametroCm) {
        super(id, codigo, marca, modelo, estadoTrabajo, condicion, diasEnTaller, tarifaBase, clienteId, clienteRut,
                clienteNombre, clienteApellido, clienteTelefono, clienteCorreo);
        this.tipoPercusion = tipoPercusion;
        this.diametroCm = diametroCm;
    }

    public Percusion(String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase, int clienteId, String clienteRut, String clienteNombre,
            String clienteApellido, String clienteTelefono, String clienteCorreo, String tipoPercusion,
            double diametroCm) {
        super(codigo, marca, modelo, estadoTrabajo, condicion, diasEnTaller, tarifaBase, clienteId, clienteRut,
                clienteNombre, clienteApellido, clienteTelefono, clienteCorreo);
        this.tipoPercusion = tipoPercusion;
        this.diametroCm = diametroCm;
    }

    @Override
    public int calcularCostoServicio() {
        int costo = getTarifaBase() + (((int) getDiametroCm() * 500))
                + (getTipoPercusion().equals("Batería") ? 8000 : 4000);
        return costo;
    }

    @Override
    public String generarDetalle() {
        return getTipoPercusion() + ", " + getDiametroCm() + " cm de diámetro";
    }

    @Override
    public String getTipo() {
        return "Percusión";
    }

    public String getTipoPercusion() {
        return tipoPercusion;
    }

    public double getDiametroCm() {
        return diametroCm;
    }

}
