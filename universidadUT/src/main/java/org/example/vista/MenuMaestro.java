package org.example.vista;

import org.example.dao.MaestroDAO;
import org.example.modelo.Maestro;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MenuMaestro {

    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
    static MaestroDAO maestroDAO = new MaestroDAO();

    // REGISTRAR
    private static void registrar() throws IOException {
        Maestro maestro = new Maestro();

        System.out.print("Número de expediente: ");
        maestro.setNoExpediente(Integer.parseInt(leer.readLine()));

        System.out.print("Nombre: ");
        maestro.setNombre(leer.readLine());

        System.out.print("CURP: ");
        maestro.setCurp(leer.readLine());

        System.out.print("Puesto: ");
        maestro.setPuesto(leer.readLine());

        System.out.print("Sueldo: ");
        maestro.setSueldo(Double.parseDouble(leer.readLine()));

        maestroDAO.inscribirMaestro(maestro);
    }

    // MOSTRAR
    private static void mostrar() {
        ArrayList<Maestro> maestros = maestroDAO.extraerMaestros();

        System.out.println("\n=== LISTA DE MAESTROS REGISTRADOS ===");

        if (maestros.isEmpty()) {
            System.out.println("No hay maestros registrados en la base de datos.");
        } else {
            for (Maestro maestro : maestros) {
                System.out.println(maestro);
            }
        }
    }

    // MODIFICAR
    private static void modificar() throws IOException {
        Maestro maestro = new Maestro();

        System.out.println("\n=== MODIFICAR MAESTRO ===");
        System.out.print("Número de expediente del maestro a modificar: ");
        maestro.setNoExpediente(Integer.parseInt(leer.readLine()));

        System.out.print("Nuevo nombre: ");
        maestro.setNombre(leer.readLine());

        System.out.print("Nueva CURP: ");
        maestro.setCurp(leer.readLine());

        System.out.print("Nuevo puesto: ");
        maestro.setPuesto(leer.readLine());

        System.out.print("Nuevo sueldo: ");
        maestro.setSueldo(Double.parseDouble(leer.readLine()));

        maestroDAO.actualizar(maestro);
    }

    // ELIMINAR / DAR DE BAJA
    private static void eliminar() throws IOException {
        System.out.println("\n=== ELIMINAR MAESTRO ===");
        System.out.print("Número de expediente del maestro a dar de baja: ");

        int expediente = Integer.parseInt(leer.readLine());

        maestroDAO.eliminar(expediente);
    }

    // BUSCAR
    private static void buscar() throws IOException {
        System.out.println("\n=== BUSCAR MAESTRO ===");
        System.out.print("Número de expediente a buscar: ");

        int expediente = Integer.parseInt(leer.readLine());

        Maestro encontrado = maestroDAO.extraerMaestro(expediente);

        if (encontrado == null) {
            System.out.println("No se encontró ningún maestro con ese número de expediente.");
        } else {
            System.out.println("\n=== MAESTRO ENCONTRADO ===");
            System.out.println(encontrado);
        }
    }

    // MENÚ
    public static void menu() throws IOException {
        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\n--- MÓDULO DE MAESTROS ---");
            System.out.println("1.- REGISTRAR MAESTRO");
            System.out.println("2.- MOSTRAR MAESTROS");
            System.out.println("3.- MODIFICAR MAESTRO");
            System.out.println("4.- ELIMINAR MAESTRO");
            System.out.println("5.- BUSCAR MAESTRO");
            System.out.println("6.- SALIR");
            System.out.print("ELIGE UNA OPCIÓN: ");

            try {
                opcion = Integer.parseInt(leer.readLine());

                switch (opcion) {
                    case 1:
                        registrar();
                        break;
                    case 2:
                        mostrar();
                        break;
                    case 3:
                        modificar();
                        break;
                    case 4:
                        eliminar();
                        break;
                    case 5:
                        buscar();
                        break;
                    case 6:
                        System.out.println("REGRESANDO AL MENÚ PRINCIPAL...");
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