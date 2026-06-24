package com.example.sistemanatacion.dao;

import com.example.sistemanatacion.database.Conexion;
import com.example.sistemanatacion.modelo.Participante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParticipanteDAO {

    // Cambiamos a una estrategia donde no cerramos la conexión globalmente
    // si Conexion.getInstance() es un Singleton.

    public void insertar(Participante p) {
        String sql = "INSERT INTO participantes (cedula, nombre, apellido, edad, correo, estado_civil, jornada, categoria, observaciones) VALUES (?,?,?,?,?,?,?,?,?)";
        // Si Conexion.getInstance() te devuelve la misma conexión siempre,
        // NO la pongas en el try-with-resources para no cerrarla.
        try {
            Connection conn = Conexion.getInstance();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, p.getCedula());
            pstmt.setString(2, p.getNombre());
            pstmt.setString(3, p.getApellido());
            pstmt.setInt(4, p.getEdad());
            pstmt.setString(5, p.getCorreo());
            pstmt.setString(6, p.getEstadoCivil());
            pstmt.setString(7, p.getJornada());
            pstmt.setString(8, p.getCategoria());
            pstmt.setString(9, p.getObservaciones());
            pstmt.executeUpdate();
            pstmt.close();
            System.out.println("Insertado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Participante> listar() {
        List<Participante> lista = new ArrayList<>();
        String sql = "SELECT * FROM participantes ORDER BY id ASC";
        try {
            Connection conn = Conexion.getInstance();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                lista.add(new Participante(
                        rs.getInt("id"),
                        rs.getString("cedula"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getInt("edad"),
                        rs.getString("correo"),
                        rs.getString("estado_civil"),
                        rs.getString("jornada"),
                        rs.getString("categoria"),
                        rs.getString("observaciones")
                ));
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void actualizar(Participante p) {
        String sql = "UPDATE participantes SET cedula=?, nombre=?, apellido=?, edad=?, correo=?, estado_civil=?, jornada=?, categoria=?, observaciones=? WHERE id=?";
        try {
            Connection conn = Conexion.getInstance();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, p.getCedula());
            pstmt.setString(2, p.getNombre());
            pstmt.setString(3, p.getApellido());
            pstmt.setInt(4, p.getEdad());
            pstmt.setString(5, p.getCorreo());
            pstmt.setString(6, p.getEstadoCivil());
            pstmt.setString(7, p.getJornada());
            pstmt.setString(8, p.getCategoria());
            pstmt.setString(9, p.getObservaciones());
            pstmt.setInt(10, p.getId());
            pstmt.executeUpdate();
            pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM participantes WHERE id=?";
        try {
            Connection conn = Conexion.getInstance();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}