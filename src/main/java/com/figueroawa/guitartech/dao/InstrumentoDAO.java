package com.figueroawa.guitartech.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.figueroawa.guitartech.database.Conexion;
import com.figueroawa.guitartech.model.Guitarra;
import com.figueroawa.guitartech.model.Instrumento;
import com.figueroawa.guitartech.model.Percusion;
import com.figueroawa.guitartech.model.Teclado;

public class InstrumentoDAO {

    // LLENAR DATOS (REUTILIZAR CODIGO)
    private void llenarDatos(PreparedStatement ps, Instrumento ins) throws SQLException {
        ps.setString(1, ins.getCodigo());
        ps.setString(2, ins.getMarca());
        ps.setString(3, ins.getModelo());
        ps.setString(4, ins.getEstadoTrabajo());
        ps.setString(5, ins.getCondicion());
        ps.setInt(6, ins.getDiasEnTaller());
        ps.setInt(7, ins.getTarifaBase());

        if (ins instanceof Guitarra) {
            Guitarra g = (Guitarra) ins;
            ps.setInt(8, g.getCantidadCuerdas());
            ps.setInt(9, g.isRequiereCambioCuerdas() ? 1 : 0);
        } else if (ins instanceof Teclado) {
            Teclado t = (Teclado) ins;
            ps.setInt(8, t.getCantidadTeclas());
            ps.setInt(9, t.isTieneTeclasPesadas() ? 1 : 0);
        } else if (ins instanceof Percusion) {
            Percusion p = (Percusion) ins;
            ps.setString(8, p.getTipoPercusion());
            ps.setDouble(9, p.getDiametroCm());
        }

    }

    // CREAR
    public boolean insertar(Instrumento ins) throws SQLException {
        String sql;
        if (ins instanceof Guitarra) {
            sql = "INSERT INTO INSTRUMENTO (CODIGO, MARCA, MODELO, ESTADO_TRABAJO, CONDICION, DIAS_EN_TALLER, TARIFA_BASE, TIPO, CANTIDAD_CUERDAS, REQUIERE_CAMBIO_CUERDAS) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, 'Guitarra', ?, ?)";

        } else if (ins instanceof Teclado) {
            sql = "INSERT INTO INSTRUMENTO (CODIGO, MARCA, MODELO, ESTADO_TRABAJO, CONDICION, DIAS_EN_TALLER, TARIFA_BASE, TIPO, CANTIDAD_TECLAS, TIENE_TECLAS_PESADAS) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, 'Teclado', ?, ?)";

        } else {
            sql = "INSERT INTO INSTRUMENTO (CODIGO, MARCA, MODELO, ESTADO_TRABAJO, CONDICION, DIAS_EN_TALLER, TARIFA_BASE, TIPO, TIPO_PERCUSION, DIAMETRO_CM) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, 'Percusión', ?, ?)";

        }

        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            llenarDatos(ps, ins);

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar instrumento: " + e);
            return false;
        }
    }

    // LEER
    public ArrayList<Instrumento> listarTodos() throws SQLException {
        ArrayList<Instrumento> lista = new ArrayList<>();
        String sql = "SELECT * FROM INSTRUMENTO ORDER BY ID";

        try (Connection conn = Conexion.obtenerConexion();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("ID");
                String codigo = rs.getString("CODIGO");
                String marca = rs.getString("MARCA");
                String modelo = rs.getString("MODELO");
                String estado = rs.getString("ESTADO_TRABAJO");
                String condicion = rs.getString("CONDICION");
                int dias = rs.getInt("DIAS_EN_TALLER");
                int tarifa = rs.getInt("TARIFA_BASE");
                String tipo = rs.getString("TIPO");

                if (tipo.equals("Guitarra")) {
                    lista.add(new Guitarra(id, codigo, marca, modelo, estado, condicion, dias, tarifa,
                            rs.getInt("CANTIDAD_CUERDAS"), rs.getInt("REQUIERE_CAMBIO_CUERDAS") == 1));
                } else if (tipo.equals("Teclado")) {
                    lista.add(new Teclado(id, codigo, marca, modelo, estado, condicion, dias, tarifa,
                            rs.getInt("CANTIDAD_TECLAS"), rs.getInt("TIENE_TECLAS_PESADAS") == 1));
                } else {
                    lista.add(new Percusion(id, codigo, marca, modelo, estado, condicion, dias, tarifa,
                            rs.getString("TIPO_PERCUSION"), rs.getDouble("DIAMETRO_CM")));
                }

            }
        } catch (SQLException e) {
            System.err.println("Error al leer datos en SQL: " + e);
        }
        return lista; 
    } 

    // ACTUALIZAR
    public boolean actualizar(Instrumento ins) throws SQLException {
        String datos_propios;

        if (ins instanceof Guitarra) {
            datos_propios = "CANTIDAD_CUERDAS = ?, REQUIERE_CAMBIO_CUERDAS = ?";
        } else if (ins instanceof Teclado) {
            datos_propios = "CANTIDAD_TECLAS = ?, TIENE_TECLAS_PESADAS = ?";
        } else {
            datos_propios = "TIPO_PERCUSION = ?, DIAMETRO_CM = ?";
        }

        String sql = "UPDATE INSTRUMENTO SET CODIGO = ?, MARCA = ?, MODELO = ?, ESTADO_TRABAJO = ?, CONDICION = ?, DIAS_EN_TALLER = ?, TARIFA_BASE = ?, "
                + datos_propios + " WHERE ID = ?";

        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            llenarDatos(ps, ins);
            ps.setInt(10, ins.getId());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar instrumento: " + e);
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM INSTRUMENTO WHERE ID = ?";

        try (Connection conn = Conexion.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar instrumento: " + e);
            return false;
        }
    }
}