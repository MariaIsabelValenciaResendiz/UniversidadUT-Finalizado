package org.example;

import org.example.dao.AlumnoDAO;
import org.example.dao.MaestroDAO;
import org.example.modelo.PersonaUT;
import org.example.vista.MenuAlumnos;
import org.example.vista.MenuMaestro;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {
        int opcion = 0;

        System.out.println("======================================");
        System.out.println("  SISTEMA UNIVERSITARIO INICIADO");
        System.out.println("======================================");

        while (opcion != 4) {
            System.out.println("\n----- MENÚ PRINCIPAL -----");
            System.out.println("1.- GESTIONAR ALUMNOS");
            System.out.println("2.- GESTIONAR MAESTROS");
            System.out.println("3.- MOSTRAR COMUNIDAD UNIVERSITARIA");
            System.out.println("4.- SALIR DEL SISTEMA");
            System.out.print("ELIGE UNA OPCIÓN: ");

            try {
                opcion = Integer.parseInt(leer.readLine());

                switch (opcion) {
                    case 1:
                        MenuAlumnos.menu();
                        break;

                    case 2:
                        MenuMaestro.menu();
                        break;

                    case 3:
                        mostrarComunidadUniversitaria();
                        break;

                    case 4:
                        System.out.println("CERRANDO SISTEMA...");
                        System.out.println("¡HASTA PRONTO!");
                        break;

                    default:
                        System.out.println("OPCIÓN INCORRECTA. Intenta de nuevo.");
                        break;
                }

            } catch (NumberFormatException | IOException error) {
                System.out.println("Error: por favor ingresa un número válido.");
            }
        }
    }

    private static void mostrarComunidadUniversitaria() {
        AlumnoDAO alumnoDAO = new AlumnoDAO();
        MaestroDAO maestroDAO = new MaestroDAO();

        ArrayList<PersonaUT> comunidad = new ArrayList<>();

        comunidad.addAll(alumnoDAO.extraerAlumnos());
        comunidad.addAll(maestroDAO.extraerMaestros());

        System.out.println("\n===== COMUNIDAD UNIVERSITARIA =====");

        if (comunidad.isEmpty()) {
            System.out.println("No hay alumnos ni maestros registrados.");
        } else {
            for (PersonaUT persona : comunidad) {
                System.out.println(persona);
            }
        }
    }
}