package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String url = "jdbc:mysql://localhost:3306/universidadUT";
    private static final String user = "root"; //para hacer usuarios nunca debemos usar "root" para el nombre de usuario
    private static final String password = "mango67";

    public static Connection conectar() {
        Connection conexion = null;
        try {
            conexion=DriverManager.getConnection(url, user, password);
            System.out.println("Conexión realizada correctamente");
        }
        catch (Exception err) {
            System.out.println("Error al conectar con MySQL \n"+err.getMessage());
        }
        return conexion;
    }
}
