package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Alumno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AlumnoDAO {

    // INSERTAR ALUMNO
    public boolean inscribirAlumno(Alumno alumno) {
        boolean inscrito = false;

        String sql = "INSERT INTO alumnos " +
                "(numExpediente, nombre, curp, grupo, promedio) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, alumno.getNumExpediente());
            stm.setString(2, alumno.getNombre());
            stm.setString(3, alumno.getCurp());
            stm.setString(4, alumno.getGrupo());
            stm.setDouble(5, alumno.getPromedio());

            int registrosAfectados = stm.executeUpdate();

            if (registrosAfectados > 0) {
                System.out.println("Alumno inscrito correctamente");
                inscrito = true;
            }

        } catch (SQLException err) {
            System.out.println("Error al inscribir al alumno: " + err.getMessage());
        }

        return inscrito;
    }

    // MOSTRAR TODOS LOS ALUMNOS
    public ArrayList<Alumno> extraerAlumnos() {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        String sql = "SELECT * FROM alumnos";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {
                Alumno alumno = new Alumno();

                alumno.setNumExpediente(rs.getInt("numExpediente"));
                alumno.setNombre(rs.getString("nombre"));
                alumno.setCurp(rs.getString("curp"));
                alumno.setGrupo(rs.getString("grupo"));
                alumno.setPromedio(rs.getDouble("promedio"));

                alumnos.add(alumno);
            }

        } catch (SQLException err) {
            System.out.println("Error al extraer alumnos: " + err.getMessage());
        }

        return alumnos;
    }

    // BUSCAR UN ALUMNO POR NÚMERO DE EXPEDIENTE
    public Alumno extraerAlumnos(int expediente) {
        Alumno alumno = null;
        String sql = "SELECT * FROM alumnos WHERE numExpediente = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, expediente);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    alumno = new Alumno();

                    alumno.setNumExpediente(rs.getInt("numExpediente"));
                    alumno.setNombre(rs.getString("nombre"));
                    alumno.setCurp(rs.getString("curp"));
                    alumno.setGrupo(rs.getString("grupo"));
                    alumno.setPromedio(rs.getDouble("promedio"));
                }
            }

        } catch (SQLException err) {
            System.out.println("Error al buscar al alumno: " + err.getMessage());
        }

        return alumno;
    }

    // ACTUALIZAR ALUMNO
    public boolean actualizar(Alumno alumno) {
        boolean actualizado = false;

        String sql = "UPDATE alumnos SET nombre = ?, curp = ?, grupo = ?, promedio = ? " +
                "WHERE numExpediente = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setString(1, alumno.getNombre());
            stm.setString(2, alumno.getCurp());
            stm.setString(3, alumno.getGrupo());
            stm.setDouble(4, alumno.getPromedio());
            stm.setInt(5, alumno.getNumExpediente());

            int registrosAfectados = stm.executeUpdate();

            if (registrosAfectados > 0) {
                System.out.println("Alumno actualizado correctamente");
                actualizado = true;
            } else {
                System.out.println("No se encontró un alumno con ese número de expediente");
            }

        } catch (SQLException err) {
            System.out.println("Error al actualizar al alumno: " + err.getMessage());
        }

        return actualizado;
    }

    // DAR DE BAJA / BORRAR ALUMNO
    public boolean darBajaAlumno(int expediente) {
        boolean eliminado = false;
        String sql = "DELETE FROM alumnos WHERE numExpediente = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql)) {

            stm.setInt(1, expediente);

            int registrosAfectados = stm.executeUpdate();

            if (registrosAfectados > 0) {
                System.out.println("Alumno dado de baja correctamente");
                eliminado = true;
            } else {
                System.out.println("No se encontró un alumno con ese número de expediente");
            }

        } catch (SQLException err) {
            System.out.println("Error al dar de baja al alumno: " + err.getMessage());
        }

        return eliminado;
    }
}