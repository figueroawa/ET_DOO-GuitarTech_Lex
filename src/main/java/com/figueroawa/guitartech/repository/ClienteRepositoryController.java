package com.figueroawa.guitartech.repository;

import java.util.ArrayList;

import com.figueroawa.guitartech.model.Cliente;

public abstract class ClienteRepositoryController {
    public abstract ArrayList<Cliente> obtenerTodos();

    public abstract boolean agregar(Cliente cli);

    public abstract boolean actualizar(Cliente cli);

    public abstract boolean eliminar(int id);
}
