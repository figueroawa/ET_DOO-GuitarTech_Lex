package com.figueroawa.guitartech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.figueroawa.guitartech.database.Conexion;
import com.figueroawa.guitartech.model.Cliente;

public class ClienteDAO {

    // LLENAR DATOS (REUTILIZAR CODIGO)
    private void llenarDatos(PreparedStatement ps, Cliente cli) throws SQLException {
        ps.setString(1, cli.getRun());
        ps.setString(2, cli.getNombre());
        ps.setString(3, cli.getApellido());
        ps.setString(4, cli.getTeléfono());
        ps.setString(5, cli.getCorreo_electronico());
    }

    //CREAR
    public boolean insertar(Cliente cli) throws SQLException {
        String sql = "INSERT INTO CLIENTE (RUN, NOMBRE, APELLIDO, TELEFONO, CORREO_ELECTRONICO"
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            llenarDatos(ps, cli);

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertal al cliente: " + e);
            return false;
        }
    }

    //LEER
    public ArrayList<Cliente> listarTodos() throws SQLException {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM CLIENTE ORDER BY ID";

        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("ID");
                String run = rs.getString("CODIGO");
                String nombre = rs.getString("MARCA");
                String apellido = rs.getString("MODELO");
                String telefono = rs.getString("CONDICION");
                String correo = rs.getString("ESTADO_TRABAJO");
                lista.add(new Cliente(id, run, nombre, apellido, telefono, correo));
            }
        } catch (SQLException e) {
            System.out.println("Error al leer los datos en SQL: " + e);
        }
        return lista;
    }

    //ACTUALIZAR
    public boolean actualizar(Cliente cli) throws SQLException {
        String sql = "UPDATE INSTRUMENTO SET RUN = ?, NOMBRE = ?, APELLIDO = ?, TELEFONO = ?, CORREO_ELECTRONICO = ?" + " WHERE ID = ?";
        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            llenarDatos(ps, cli);
            ps.setInt(6, cli.getId());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente: " + e);
            return false;
        }
    }

    //ELIMINAR
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM CLIENTE WHERE ID = ?";

        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente: " + e);
            return false;
        }
    }
}
