package com.figueroawa.guitartech.controller;

import java.util.ArrayList;

import com.figueroawa.guitartech.model.Instrumento;
import com.figueroawa.guitartech.repository.InstrumentoRepository;
import com.figueroawa.guitartech.repository.InstrumentoRepositoryController;

public class InstrumentoController {
    private InstrumentoRepositoryController repositorio = new InstrumentoRepository();

    // VALIDACION DE TEXTO (REUTILIZAR CODIGO)

    private void validarInstrumento(Instrumento ins) {
        if (ins.getCodigo().isBlank() || ins.getMarca().isBlank() || ins.getModelo().isBlank()
                || ins.getEstadoTrabajo().isBlank() || ins.getCondicion().isBlank()) {
            throw new IllegalArgumentException("Error: Campos obligatorios sin datos.");
        }
        if (ins.getDiasEnTaller() < 0 || ins.getTarifaBase() < 0) {
            throw new IllegalArgumentException("Error: diasEnTaller o tarifaBase menores a 0.");
        }
    }

    public ArrayList<Instrumento> obtenerInstrumentos() {
        return repositorio.obtenerTodos();
    }

    public void registrarInstrumento(Instrumento ins) {
        validarInstrumento(ins);
        repositorio.agregar(ins);
    }

    public void actualizarInstrumento(Instrumento ins) {
        validarInstrumento(ins);
        repositorio.actualizar(ins);
    }

    public void eliminarInstrumento(int id) {
        repositorio.eliminar(id);
    }

}
