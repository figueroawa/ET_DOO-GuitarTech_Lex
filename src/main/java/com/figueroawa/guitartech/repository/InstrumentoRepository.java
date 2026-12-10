package com.figueroawa.guitartech.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import com.figueroawa.guitartech.dao.InstrumentoDAO;
import com.figueroawa.guitartech.model.Instrumento;

public class InstrumentoRepository extends InstrumentoRepositoryController {
    private InstrumentoDAO dao = new InstrumentoDAO();

    @Override
    public ArrayList<Instrumento> obtenerTodos() {
        try {
            return dao.listarTodos();
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los instrumentos: " + e.getMessage());
        }
    }

    @Override
    public void agregar(Instrumento ins) {
        try {
            dao.insertar(ins);
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar el instrumento: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Instrumento ins) {
        try {
            dao.actualizar(ins);
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el instrumento: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        try {
            dao.eliminar(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error al elminar el instrumento: " + e.getMessage());
        }
    }
}
