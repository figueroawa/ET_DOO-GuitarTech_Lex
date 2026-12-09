package com.figueroawa.guitartech.Controller;

import java.util.ArrayList;

import com.figueroawa.guitartech.Repository.InstrumentoRepository;
import com.figueroawa.guitartech.Repository.InstrumentoRepositoryController;
import com.figueroawa.guitartech.model.Instrumento;

public class InstrumentoController {
    private InstrumentoRepositoryController repositorio = new InstrumentoRepository();

    //VALIDACION DE TEXTO (REUTILIZAR CODIGO)

    private void validarInstrumento(Instrumento ins){
        if (ins.getCodigo().isBlank() || ins.getMarca().isBlank() || ins.getModelo().isBlank() || ins.getEstadoTrabajo().isBlank() || ins.getCondicion().isBlank()) {
            throw new IllegalArgumentException("TODOS los campos son OBLIGATORIOS >:(");
        }
        if (ins.getDiasEnTaller() < 0 || ins.getTarifaBase() < 0) {
            throw new IllegalArgumentException("Dias en taller ni Tarifa base pueden ser números negativos >:(");
        }
    }

    public ArrayList<Instrumento> obtenerInstrumentos(){
        return repositorio.obtenerTodos();
    }

    public void registrarInstrumento(Instrumento ins){
        validarInstrumento(ins);
        repositorio.agregar(ins);
    }

        public void actualizarInstrumento(Instrumento ins){
        validarInstrumento(ins);
        repositorio.actualizar(ins);
    }

        public void eliminarInstrumento(int id){
        repositorio.eliminar(id);
    }
    
}
