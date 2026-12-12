package com.figueroawa.guitartech.repository;

import java.sql.SQLException;
import java.util.ArrayList;

import com.figueroawa.guitartech.dao.ClienteDAO;
import com.figueroawa.guitartech.model.Cliente;

public class ClienteRepository extends ClienteRepositoryController{
    private ClienteDAO dao = new ClienteDAO();

    @Override
    public ArrayList<Cliente> obtenerTodos(){
        try {
            return dao.listarTodos();
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los clientes: " + e.getMessage());
        }
    }

    @Override
    public boolean agregar(Cliente cli) {
        try {
            return dao.insertar(cli);
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar el cliente: " + e.getMessage());
        }
    }

    @Override
    public boolean actualizar(Cliente cli) {
        try {
            return dao.actualizar(cli);
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el cliente: " + e.getMessage());
        }
    }

    @Override
    public boolean eliminar(int id) {
        try {
            return dao.eliminar(id);
        } catch (SQLException e) {
            throw new RuntimeException("Error al elminar el cliente: " + e.getMessage());
        }
    }
}
