package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Maestro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MaestroDAO {

    // INSCRIBIR MAESTRO
    public boolean inscribirMaestro(Maestro maestro) {
        boolean registrado = false;

        String sql = "INSERT INTO maestros " +
                "(noExpediente, nombre, curp, puesto, sueldo) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, maestro.getNoExpediente());
            stm.setString(2, maestro.getNombre());
            stm.setString(3, maestro.getCurp());
            stm.setString(4, maestro.getPuesto());
            stm.setDouble(5, maestro.getSueldo());

            int filasAfectadas = stm.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Maestro inscrito correctamente.");
                registrado = true;
            }

        } catch (SQLException err) {
            System.out.println("Error al inscribir al maestro: " + err.getMessage());
        }

        return registrado;
    }

    // MOSTRAR TODOS LOS MAESTROS
    public ArrayList<Maestro> extraerMaestros() {
        ArrayList<Maestro> listaMaestros = new ArrayList<>();
        String sql = "SELECT * FROM maestros";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {
                Maestro maestro = new Maestro();

                maestro.setNoExpediente(rs.getInt("noExpediente"));
                maestro.setNombre(rs.getString("nombre"));
                maestro.setCurp(rs.getString("curp"));
                maestro.setPuesto(rs.getString("puesto"));
                maestro.setSueldo(rs.getDouble("sueldo"));

                listaMaestros.add(maestro);
            }

        } catch (SQLException err) {
            System.out.println("Error al extraer maestros: " + err.getMessage());
        }

        return listaMaestros;
    }

    // BUSCAR UN MAESTRO POR NÚMERO DE EXPEDIENTE
    public Maestro extraerMaestro(int noExpediente) {
        Maestro maestro = null;
        String sql = "SELECT * FROM maestros WHERE noExpediente = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, noExpediente);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    maestro = new Maestro();

                    maestro.setNoExpediente(rs.getInt("noExpediente"));
                    maestro.setNombre(rs.getString("nombre"));
                    maestro.setCurp(rs.getString("curp"));
                    maestro.setPuesto(rs.getString("puesto"));
                    maestro.setSueldo(rs.getDouble("sueldo"));
                }
            }

        } catch (SQLException err) {
            System.out.println("Error al buscar al maestro: " + err.getMessage());
        }

        return maestro;
    }

    // ACTUALIZAR MAESTRO
    public boolean actualizar(Maestro maestro) {
        boolean actualizado = false;

        String sql = "UPDATE maestros SET nombre = ?, curp = ?, puesto = ?, sueldo = ? " +
                "WHERE noExpediente = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setString(1, maestro.getNombre());
            stm.setString(2, maestro.getCurp());
            stm.setString(3, maestro.getPuesto());
            stm.setDouble(4, maestro.getSueldo());
            stm.setInt(5, maestro.getNoExpediente());

            int filasAfectadas = stm.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Maestro actualizado correctamente.");
                actualizado = true;
            } else {
                System.out.println("No se encontró ningún maestro con ese número de expediente.");
            }

        } catch (SQLException err) {
            System.out.println("Error al actualizar el maestro: " + err.getMessage());
        }

        return actualizado;
    }

    // DAR DE BAJA / ELIMINAR MAESTRO
    public boolean eliminar(int noExpediente) {
        boolean eliminado = false;
        String sql = "DELETE FROM maestros WHERE noExpediente = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, noExpediente);

            int filasAfectadas = stm.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Maestro eliminado correctamente.");
                eliminado = true;
            } else {
                System.out.println("No se encontró ningún maestro con ese número de expediente.");
            }

        } catch (SQLException err) {
            System.out.println("Error al eliminar el maestro: " + err.getMessage());
        }

        return eliminado;
    }
}