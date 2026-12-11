package com.figueroawa.guitartech.controller;

import java.util.ArrayList;

import com.figueroawa.guitartech.model.Guitarra;
import com.figueroawa.guitartech.model.Instrumento;
import com.figueroawa.guitartech.model.Percusion;
import com.figueroawa.guitartech.model.Teclado;
import com.figueroawa.guitartech.repository.InstrumentoRepository;
import com.figueroawa.guitartech.repository.InstrumentoRepositoryController;

public class InstrumentoController {
    private InstrumentoRepositoryController repositorio = new InstrumentoRepository();

    // CREAR
    public boolean registrarInstrumento(String codigoString, String tipo, String marca, String modelo,
            String estadoTrabajo,
            String condicion,
            String diasEnTallerString, String tarifaBaseString, String atributoUnico1, String atributoUnico2) {
        if (codigoString == null || tipo == null || marca == null || modelo == null
                || estadoTrabajo == null | condicion == null
                || diasEnTallerString == null || tarifaBaseString == null || atributoUnico1 == null
                || atributoUnico2 == null || codigoString.isBlank() || tipo.isBlank() || marca.isBlank()
                || modelo.isBlank()
                || estadoTrabajo.isBlank() || condicion.isBlank() || diasEnTallerString.isBlank()
                || tarifaBaseString.isBlank() || atributoUnico1.isBlank() || atributoUnico2.isBlank()) {
            return false;
        }

        try {
            int codigoInt = Integer.parseInt(codigoString);
            int diasEnTaller = Integer.parseInt(diasEnTallerString);
            int tarifaBase = Integer.parseInt(tarifaBaseString);

            if (codigoInt < 0 || codigoInt > 999) {
                return false;
            }

            if (diasEnTaller < 0 || tarifaBase < 5000 || tarifaBase > 100000) {
                return false;
            }

            String codigo = new String("LTH-" + codigoInt);

            switch (tipo) {
                case "Guitarra":
                    int cantidadCuerdas = Integer.parseInt(atributoUnico1);
                    boolean requiereCambioCuerdas = atributoUnico2.equals("s");
                    Guitarra g = new Guitarra(codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller, tarifaBase,
                            cantidadCuerdas, requiereCambioCuerdas);
                    return repositorio.agregar(g);
                case "Teclado":
                    int cantidadTeclas = Integer.parseInt(atributoUnico1);
                    boolean tieneTeclasPesadas = atributoUnico2.equals("s");
                    Teclado t = new Teclado(codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(), condicion.trim(),
                            diasEnTaller, tarifaBase,
                            cantidadTeclas, tieneTeclasPesadas);
                    return repositorio.agregar(t);
                case "Percusión":
                    double diametroCm = Double.parseDouble(atributoUnico2);
                    Percusion p = new Percusion(codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller,
                            tarifaBase, atributoUnico1.trim(), diametroCm);
                    return repositorio.agregar(p);
                default:
                    return false;
            }

        } catch (Exception e) {
            System.out.println("Error al registrar instrumento: " + e);
            return false;
        }
    }

    // LEER
    public ArrayList<Instrumento> obtenerInstrumentos() {
        return repositorio.obtenerTodos();
    }

    // ACTUALIZAR
    public boolean actualizarInstrumento(int id, String codigoString, String tipo, String marca, String modelo,
            String estadoTrabajo,
            String condicion,
            String diasEnTallerString, String tarifaBaseString, String atributoUnico1, String atributoUnico2) {
        if (id <= 0 || codigoString == null || tipo == null || marca == null || modelo == null
                || estadoTrabajo == null | condicion == null
                || diasEnTallerString == null || tarifaBaseString == null || atributoUnico1 == null
                || atributoUnico2 == null || codigoString.isBlank() || tipo.isBlank() || marca.isBlank()
                || modelo.isBlank()
                || estadoTrabajo.isBlank() || condicion.isBlank() || diasEnTallerString.isBlank()
                || tarifaBaseString.isBlank() || atributoUnico1.isBlank() || atributoUnico2.isBlank()) {
            return false;
        }

        try {
            int codigoInt = Integer.parseInt(codigoString);
            int diasEnTaller = Integer.parseInt(diasEnTallerString);
            int tarifaBase = Integer.parseInt(tarifaBaseString);

            if (codigoInt < 0 || codigoInt > 999) {
                return false;
            }

            if (diasEnTaller < 0 || tarifaBase < 5000 || tarifaBase > 100000) {
                return false;
            }

            String codigo = new String("LTH-" + codigoInt);

            switch (tipo) {
                case "Guitarra":
                    int cantidadCuerdas = Integer.parseInt(atributoUnico1);
                    boolean requiereCambioCuerdas = atributoUnico2.equals("s");
                    Guitarra g = new Guitarra(id, codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller,
                            tarifaBase,
                            cantidadCuerdas, requiereCambioCuerdas);
                    return repositorio.actualizar(g);
                case "Teclado":
                    int cantidadTeclas = Integer.parseInt(atributoUnico1);
                    boolean tieneTeclasPesadas = atributoUnico2.equals("s");
                    Teclado t = new Teclado(id, codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller,
                            tarifaBase, cantidadTeclas, tieneTeclasPesadas);
                    return repositorio.actualizar(t);
                case "Percusión":
                    double diametroCm = Double.parseDouble(atributoUnico2);
                    Percusion p = new Percusion(id, codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller,
                            tarifaBase, tipo, diametroCm);
                    return repositorio.actualizar(p);
                default:
                    return false;
            }

        } catch (Exception e) {
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminarInstrumento(int id) {
        if (id <= 0) {
            return false;
        }

        return repositorio.eliminar(id);
    }
}