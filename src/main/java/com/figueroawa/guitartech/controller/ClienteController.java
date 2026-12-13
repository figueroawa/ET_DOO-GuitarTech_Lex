package com.figueroawa.guitartech.controller;

import java.util.ArrayList;

import com.figueroawa.guitartech.model.Cliente;
import com.figueroawa.guitartech.repository.ClienteRepository;
import com.figueroawa.guitartech.repository.ClienteRepositoryController;

public class ClienteController {
    private ClienteRepositoryController repositorio = new ClienteRepository();

    // CREAR
    public boolean registrarCliente(String rut, String nombre, String apellido, String telefono,
            String correo) {

        // Comprobación de nulls
        if (rut == null || nombre == null || apellido == null || telefono == null
                || correo == null) {
            return false;
        }

        // Comprobación de .isBlank()
        if (rut.isBlank() || nombre.isBlank() || apellido.isBlank() || telefono.isBlank()
                || correo.isBlank()) {
            return false;
        }

        try {
            Cliente c = new Cliente(rut.trim(), nombre.trim(), apellido.trim(), telefono.trim(), correo.trim());
            return repositorio.agregar(c);
        } catch (Exception e) {
            System.out.println("Error al registrar cliente: " + e);
            return false;
        }
    }

    // LEER
    public ArrayList<Cliente> obtenerClientes() {
        try {
            return repositorio.obtenerTodos();
        } catch (Exception e) {
            System.out.println("Error al obtener los clientes: " + e);
            return new ArrayList<>();
        }
    }

    // ACTUALIZAR
    public boolean actualizarCliente(int id, String rut, String nombre, String apellido, String telefono,
            String correo) {

        // Comprobar que id sea mayor a 0
        if (id <= 0) {
            return false;
        }
        // Comprobación de nulls
        if (rut == null || nombre == null || apellido == null || telefono == null
                || correo == null) {
            return false;
        }

        // Comprobación de .isBlank()
        if (rut.isBlank() || nombre.isBlank() || apellido.isBlank() || telefono.isBlank()
                || correo.isBlank()) {
            return false;
        }
        try {
            Cliente c = new Cliente(id, rut.trim(), nombre.trim(), apellido.trim(), telefono.trim(), correo.trim());
            return repositorio.actualizar(c);
        } catch (Exception e) {
            System.out.println("Error al actualizar cliente: " + e);
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminarCliente(int id) {
        if (id <= 0) {
            return false;
        }

        try {
            return repositorio.eliminar(id);
        } catch (Exception e) {
            System.out.println("Error al eliminar el cliente: " + e);
            return false;
        }
    }
}
