package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.modelo.Alumno;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuAlumnos {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
    static AlumnoDAO alumnoDAO = new AlumnoDAO();

    // INSCRIBIR
    private static void inscribir() throws IOException {
        Alumno alumno = new Alumno();

        System.out.print("Número de expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));

        System.out.print("Nombre: ");
        alumno.setNombre(leer.readLine());

        System.out.print("CURP: ");
        alumno.setCurp(leer.readLine());

        System.out.print("Grupo: ");
        alumno.setGrupo(leer.readLine());

        System.out.print("Promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));

        alumnoDAO.inscribirAlumno(alumno);
    }

    // MOSTRAR
    private static void mostrar() {
        ArrayList<Alumno> alumnos = alumnoDAO.extraerAlumnos();

        System.out.println("\n------ LISTA DE ALUMNOS ------");

        if (alumnos.isEmpty()) {
            System.out.println("No hay alumnos registrados.");
        } else {
            for (Alumno alumno : alumnos) {
                System.out.println(alumno);
            }
        }
    }

    // ACTUALIZAR
    private static void actualizar() throws IOException {
        Alumno alumno = new Alumno();

        System.out.print("Número de expediente del alumno a actualizar: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));

        System.out.print("Nuevo nombre: ");
        alumno.setNombre(leer.readLine());

        System.out.print("Nuevo CURP: ");
        alumno.setCurp(leer.readLine());

        System.out.print("Nuevo grupo: ");
        alumno.setGrupo(leer.readLine());

        System.out.print("Nuevo promedio: ");
        alumno.setPromedio(Double.parseDouble(leer.readLine()));

        alumnoDAO.actualizar(alumno);
    }

    // DAR DE BAJA
    private static void darBaja() throws IOException {
        System.out.print("Número de expediente del alumno a dar de baja: ");
        int expediente = Integer.parseInt(leer.readLine());

        alumnoDAO.darBajaAlumno(expediente);
    }

    // BUSCAR
    private static void buscar() throws IOException {
        System.out.print("Ingresa el número de expediente a buscar: ");
        int expediente = Integer.parseInt(leer.readLine());

        Alumno aEncontrado = alumnoDAO.extraerAlumnos(expediente);

        if (aEncontrado == null) {
            System.out.println("No se encontró ningún alumno con el expediente " + expediente);
        } else {
            System.out.println("\n=== ALUMNO ENCONTRADO ===");
            System.out.println(aEncontrado);
        }
    }

    // MENÚ PRINCIPAL
    public static void menu() throws IOException {
        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\n===== MENÚ DE ALUMNOS =====");
            System.out.println("1.- INSCRIBIR ALUMNO");
            System.out.println("2.- MOSTRAR ALUMNOS");
            System.out.println("3.- ACTUALIZAR UN ALUMNO");
            System.out.println("4.- DAR DE BAJA UN ALUMNO");
            System.out.println("5.- BUSCAR UN ALUMNO");
            System.out.println("6.- SALIR");
            System.out.print("ELIGE UNA OPCIÓN: ");

            try {
                opcion = Integer.parseInt(leer.readLine());

                switch (opcion) {
                    case 1:
                        inscribir();
                        break;

                    case 2:
                        mostrar();
                        break;

                    case 3:
                        actualizar();
                        break;

                    case 4:
                        darBaja();
                        break;

                    case 5:
                        buscar();
                        break;

                    case 6:
                        System.out.println("HAS SALIDO DE LA APLICACIÓN");
                        System.out.println("BUEN DÍA, ¡REGRESA PRONTO!");
                        break;

                    default:
                        System.out.println("OPCIÓN INCORRECTA");
                        break;
                }

            } catch (NumberFormatException err) {
                System.out.println("Error: escribe un número válido.");
            }
        }
    }
}

