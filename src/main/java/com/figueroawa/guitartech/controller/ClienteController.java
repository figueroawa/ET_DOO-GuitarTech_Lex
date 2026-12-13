package com.figueroawa.guitartech.controller;

import java.util.ArrayList;

import com.figueroawa.guitartech.model.Cliente;
import com.figueroawa.guitartech.repository.ClienteRepository;
import com.figueroawa.guitartech.repository.ClienteRepositoryController;


public class ClienteController {
    private ClienteRepositoryController repositorio = new ClienteRepository();

    // CREAR
    public boolean registrarCliente(String run, String nombre, String apellido, String telefono,
            String correo) {

        // Comprobación de nulls
        if (run == null || nombre == null || apellido == null || telefono == null
                || correo == null) {
            return false;
        }

        // Comprobación de .isBlank()
        if (run.isBlank() || nombre.isBlank() || apellido.isBlank() || telefono.isBlank()
                || correo.isBlank()) {
            return false;
        }

        try {
            Cliente c = new Cliente(run, nombre, apellido, telefono, correo);
            return repositorio.agregar(c);
        } catch (Exception e) {
            System.out.println("Error al registrar Cliente: " + e);
            return false;
        }
    }

    // LEER
    public ArrayList<Cliente> obtenerClientes() {
        return repositorio.obtenerTodos();
    }

    // ACTUALIZAR
    public boolean actualizarCliente(int id, String run, String nombre, String apellido, String telefono,
            String correo) {

        // Comprobar que id sea mayor a 0
        if (id <= 0) {
            return false;
        }
        // Comprobación de nulls
        if (run == null || nombre == null || apellido == null || telefono == null
                || correo == null) {
            return false;
        }

        // Comprobación de .isBlank()
        if (run.isBlank() || nombre.isBlank() || apellido.isBlank() || telefono.isBlank()
                || correo.isBlank()) {
            return false;
        }
        try {
        Cliente c = new Cliente(id, run.trim(), nombre.trim(), apellido.trim(), telefono.trim(), correo.trim());
            return repositorio.actualizar(c);
        } catch (Exception e) {
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminarCliente(int id) {
        if (id <= 0) {
            return false;
        }

        return repositorio.eliminar(id);
    }
}
