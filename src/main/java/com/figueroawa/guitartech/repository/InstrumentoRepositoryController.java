package com.figueroawa.guitartech.repository;

import java.util.ArrayList;

import com.figueroawa.guitartech.model.Instrumento;

public abstract class InstrumentoRepositoryController {
    public abstract ArrayList<Instrumento> obtenerTodos();

    public abstract boolean agregar(Instrumento ins);

    public abstract boolean actualizar(Instrumento ins);

    public abstract boolean eliminar(int id);

}
