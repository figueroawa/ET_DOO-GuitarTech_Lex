package com.figueroawa.guitartech.model;

public class Teclado extends Instrumento {
    private int cantidadTeclas;
    private boolean tieneTeclasPesadas;

    public Teclado(int id, String codigo, String marca, String modelo, String estadoTrabajo, String condicion,
            int diasEnTaller, int tarifaBase, int clienteId, String clienteRut, String clienteNombre,
            String clienteApellido, String clienteTelefono, String clienteCorreo, int cantidadTeclas, boolean tieneTeclasPesadas) {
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
        int costoPorTeclas;
        if (getCantidadTeclas() >= 76) {
            costoPorTeclas = 12000;
        } else {
            costoPorTeclas = 8000;
        }

        int costo = getTarifaBase() + costoPorTeclas + (isTieneTeclasPesadas() ? 3000 : 0);
        return costo;
    }

    public String getTipo() {
        return "Teclado";
    }

    public int getCantidadTeclas() {
        return cantidadTeclas;
    }

    public boolean isTieneTeclasPesadas() {
        return tieneTeclasPesadas;
    }

    // Devuelve "Sí" si el boolean es true, "No" si es false
    public String getTieneTeclasPesadasString() {
        if (tieneTeclasPesadas) {
            return new String("Sí");
        } else {
            return new String("No");
        }
    }

}
