package com.figueroawa.guitartech.controller;

import java.util.ArrayList;

import com.figueroawa.guitartech.model.Cliente;
import com.figueroawa.guitartech.model.Guitarra;
import com.figueroawa.guitartech.model.Instrumento;
import com.figueroawa.guitartech.model.Percusion;
import com.figueroawa.guitartech.model.Teclado;
import com.figueroawa.guitartech.repository.InstrumentoRepository;
import com.figueroawa.guitartech.repository.InstrumentoRepositoryController;

public class InstrumentoController {
    private InstrumentoRepositoryController repositorio = new InstrumentoRepository();
    private ClienteController clienteController = new ClienteController();
    private ArrayList<Cliente> listaClientes;

    // CREAR
    // Cada subclase de Instrumento tiene 2 atributos únicos, por lo que se utilizan
    // las variables genéricas atributoUnico1 y atributoUnico2 para todas, haciendo
    // la conversión correspondiente según el tipo de instrumento
    public boolean registrarInstrumento(String clienteIdString, String codigo,
            String tipo, String marca, String modelo,
            String estadoTrabajo, String condicion, String diasEnTallerString, String tarifaBaseString,
            String atributoUnico1, String atributoUnico2) {

        listaClientes = clienteController.obtenerClientes();

        // Comprobación de nulls
        if (listaClientes == null || clienteIdString == null || codigo == null || tipo == null || marca == null
                || modelo == null || estadoTrabajo == null || condicion == null
                || diasEnTallerString == null || tarifaBaseString == null
                || atributoUnico1 == null || atributoUnico2 == null) {
            return false;
        }

        // Comprobación de .isBlank()
        if (clienteIdString.isBlank() || codigo.isBlank() || tipo.isBlank() || marca.isBlank() || modelo.isBlank()
                || estadoTrabajo.isBlank() || condicion.isBlank() || diasEnTallerString.isBlank()
                || tarifaBaseString.isBlank() || atributoUnico1.isBlank() || atributoUnico2.isBlank()) {
            return false;
        }

        try {
            // Conversión de código a int para comprobar que cumpla con formato LTH-000
            int codigoInt = Integer.parseInt(codigo);

            int clienteId = Integer.parseInt(clienteIdString);
            int diasEnTaller = Integer.parseInt(diasEnTallerString);
            int tarifaBase = Integer.parseInt(tarifaBaseString);

            // ID de cliente mayor a cero
            if (clienteId <= 0) {
                return false;
            }

            // Código entre 1 y 999
            if (codigoInt < 1 || codigoInt > 999) {
                return false;
            }

            // Reglas de negocio: Días en taller positivos o 0, tarifa entre 5000 y 100000
            if (diasEnTaller < 0 || tarifaBase < 5000 || tarifaBase > 100000) {
                return false;
            }

            // Darle formato apropiado al código si cumple las validaciones
            if (codigoInt <= 9) {
                codigo = "LTH-00" + codigoInt;
            } else if (codigoInt <= 99) {
                codigo = "LTH-0" + codigoInt;
            } else {
                codigo = "LTH-" + codigoInt;
            }

            // Creación de objeto cliente
            Cliente cli = null;
            for (Cliente c : listaClientes) {
                if (c.getId() == clienteId) {
                    cli = c;
                    break;
                }
            }

            // Comprobar que hay un cliente con esa ID
            if (cli == null) {
                return false;
            }

            // Crear objetos y agregar a repositorio
            switch (tipo) {
                // Guitarra
                case "Guitarra":
                    int cantidadCuerdas = Integer.parseInt(atributoUnico1);

                    // Comprobar que la cantidad de cuerdas no sea 0 ni negativa
                    if (cantidadCuerdas < 1) {
                        return false;
                    }

                    boolean requiereCambioCuerdas = atributoUnico2.equals("s");
                    Guitarra g = new Guitarra(codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller, tarifaBase,
                            cli.getId(), cli.getRut(), cli.getNombre(), cli.getApellido(), cli.getTelefono(),
                            cli.getCorreoElectronico(),
                            cantidadCuerdas, requiereCambioCuerdas);
                    return repositorio.agregar(g);
                // Teclado
                case "Teclado":
                    int cantidadTeclas = Integer.parseInt(atributoUnico1);

                    // Comprobar que la cantidad de teclas no sea negativa
                    if (cantidadTeclas < 0) {
                        return false;
                    }

                    boolean tieneTeclasPesadas = atributoUnico2.equals("s");
                    Teclado t = new Teclado(codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(), condicion.trim(),
                            diasEnTaller, tarifaBase,
                            cli.getId(), cli.getRut(), cli.getNombre(), cli.getApellido(), cli.getTelefono(),
                            cli.getCorreoElectronico(),
                            cantidadTeclas, tieneTeclasPesadas);
                    return repositorio.agregar(t);
                // Percusión
                case "Percusión":
                    double diametroCm = Double.parseDouble(atributoUnico2);

                    // Comprobar que el diámetro no sea 0 ni negativo
                    if (diametroCm < 1) {
                        return false;
                    }

                    Percusion p = new Percusion(codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller, tarifaBase,
                            cli.getId(), cli.getRut(), cli.getNombre(), cli.getApellido(), cli.getTelefono(),
                            cli.getCorreoElectronico(),
                            atributoUnico1.trim(), diametroCm);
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
        try {
            return repositorio.obtenerTodos();
        } catch (Exception e) {
            System.out.println("Error al obtener los instrumentos: " + e);
            return new ArrayList<>();
        }
    }

    // ACTUALIZAR
    public boolean actualizarInstrumento(int id, String clienteIdString,
            String codigo, String tipo, String marca,
            String modelo,
            String estadoTrabajo, String condicion, String diasEnTallerString, String tarifaBaseString,
            String atributoUnico1, String atributoUnico2) {

        listaClientes = clienteController.obtenerClientes();

        // Comprobar que id sea mayor a 0
        if (id <= 0) {
            return false;
        }

        // Comprobación de nulls
        if (listaClientes == null || clienteIdString == null || codigo == null || tipo == null || marca == null
                || modelo == null || estadoTrabajo == null || condicion == null
                || diasEnTallerString == null || tarifaBaseString == null
                || atributoUnico1 == null || atributoUnico2 == null) {
            return false;
        }

        // Comprobación de .isBlank()
        if (clienteIdString.isBlank() || codigo.isBlank() || tipo.isBlank() || marca.isBlank() || modelo.isBlank()
                || estadoTrabajo.isBlank() || condicion.isBlank() || diasEnTallerString.isBlank()
                || tarifaBaseString.isBlank() || atributoUnico1.isBlank() || atributoUnico2.isBlank()) {
            return false;
        }
        try {
            // Conversión de código a int para comprobar que cumpla con formato LTH-000
            int codigoInt = Integer.parseInt(codigo);

            int clienteId = Integer.parseInt(clienteIdString);
            int diasEnTaller = Integer.parseInt(diasEnTallerString);
            int tarifaBase = Integer.parseInt(tarifaBaseString);

            // ID de cliente mayor a cero
            if (clienteId <= 0) {
                return false;
            }

            // Código entre 1 y 999
            if (codigoInt < 1 || codigoInt > 999) {
                return false;
            }

            // Reglas de negocio: Días en taller positivos o 0, tarifa entre 5000 y 100000
            if (diasEnTaller < 0 || tarifaBase < 5000 || tarifaBase > 100000) {
                return false;
            }

            // Darle formato apropiado al código si cumple las validaciones
            if (codigoInt <= 9) {
                codigo = "LTH-00" + codigoInt;
            } else if (codigoInt <= 99) {
                codigo = "LTH-0" + codigoInt;
            } else {
                codigo = "LTH-" + codigoInt;
            }

            // Creación de objeto cliente
            Cliente cli = null;
            for (Cliente c : listaClientes) {
                if (c.getId() == clienteId) {
                    cli = c;
                    break;
                }
            }

            // Comprobar que hay un cliente con esa ID
            if (cli == null) {
                return false;
            }

            // Crear objetos y actualizar en repositorio
            switch (tipo) {
                // Guitarra
                case "Guitarra":
                    int cantidadCuerdas = Integer.parseInt(atributoUnico1);

                    // Comprobar que la cantidad de cuerdas no sea 0 ni negativa
                    if (cantidadCuerdas < 1) {
                        return false;
                    }

                    boolean requiereCambioCuerdas = atributoUnico2.equals("s");
                    Guitarra g = new Guitarra(id, codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller,
                            tarifaBase,
                            cli.getId(), cli.getRut(), cli.getNombre(), cli.getApellido(), cli.getTelefono(),
                            cli.getCorreoElectronico(),
                            cantidadCuerdas, requiereCambioCuerdas);
                    return repositorio.actualizar(g);
                // Teclado
                case "Teclado":
                    int cantidadTeclas = Integer.parseInt(atributoUnico1);

                    // Comprobar que la cantidad de teclas no sea negativa
                    if (cantidadTeclas < 0) {
                        return false;
                    }

                    boolean tieneTeclasPesadas = atributoUnico2.equals("s");
                    Teclado t = new Teclado(id, codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller,
                            tarifaBase,
                            cli.getId(), cli.getRut(), cli.getNombre(), cli.getApellido(), cli.getTelefono(),
                            cli.getCorreoElectronico(),
                            cantidadTeclas, tieneTeclasPesadas);
                    return repositorio.actualizar(t);
                // Percusión
                case "Percusión":
                    double diametroCm = Double.parseDouble(atributoUnico2);

                    // Comprobar que el diámetro no sea 0 ni negativo
                    if (diametroCm < 1) {
                        return false;
                    }

                    Percusion p = new Percusion(id, codigo, marca.trim(), modelo.trim(), estadoTrabajo.trim(),
                            condicion.trim(), diasEnTaller,
                            tarifaBase,
                            cli.getId(), cli.getRut(), cli.getNombre(), cli.getApellido(), cli.getTelefono(),
                            cli.getCorreoElectronico(),
                            atributoUnico1.trim(), diametroCm);
                    return repositorio.actualizar(p);
                default:
                    return false;
            }

        } catch (Exception e) {
            System.out.println("Error al actualizar instrumento: " + e);
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminarInstrumento(int id) {
        if (id <= 0) {
            return false;
        }

        try {
            return repositorio.eliminar(id);
        } catch (Exception e) {
            System.out.println("Error al eliminar el instrumento: " + e);
            return false;
        }
    }
}