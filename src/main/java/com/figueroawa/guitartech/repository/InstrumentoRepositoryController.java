package com.figueroawa.guitartech.repository;

import java.util.ArrayList;

import com.figueroawa.guitartech.model.Instrumento;

public abstract class InstrumentoRepositoryController {
    public abstract ArrayList<Instrumento> obtenerTodos();

    public abstract void agregar(Instrumento ins);

    public abstract void actualizar(Instrumento ins);

    public abstract void eliminar(int id);

}
