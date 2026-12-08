package sv.edu.ufg.laboratorio4;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionAlumnos gestion = new GestionAlumnos();

        try (Scanner entrada = new Scanner(System.in)) {
            boolean continuar = true;

            while (continuar) {
                mostrarMenu();
                if (!entrada.hasNextLine()) {
                    break;
                }
                String opcion = entrada.nextLine().trim();

                switch (opcion) {
                    case "1":
                        importarEstudiantes(entrada, gestion);
                        break;
                    case "2":
                        System.out.println("\nESTUDIANTES IMPORTADOS");
                        gestion.mostrarAlumnos();
                        break;
                    case "3":
                        ordenarYMostrar(gestion, ComparadoresAlumno.POR_CARNET,
                                "ORDEN POR CARNET (ASCENDENTE)");
                        break;
                    case "4":
                        ordenarYMostrar(gestion, ComparadoresAlumno.POR_APELLIDO,
                                "ORDEN POR APELLIDO (ASCENDENTE)");
                        break;
                    case "5":
                        ordenarYMostrar(gestion, ComparadoresAlumno.POR_PROMEDIO,
                                "ORDEN POR PROMEDIO (DESCENDENTE)");
                        break;
                    case "6":
                        continuar = false;
                        System.out.println("Programa finalizado.");
                        break;
                    default:
                        System.out.println("Opción no válida. Ingrese un número del 1 al 6.");
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\nLABORATORIO 4 - GESTIÓN DE ALUMNOS");
        System.out.println("1. Importar estudiantes desde Excel.");
        System.out.println("2. Mostrar estudiantes importados.");
        System.out.println("3. Ordenar por carnet (ascendente).");
        System.out.println("4. Ordenar por apellido (ascendente).");
        System.out.println("5. Ordenar por promedio (descendente).");
        System.out.println("6. Salir.");
        System.out.print("Seleccione una opción: ");
    }

    private static void importarEstudiantes(Scanner entrada, GestionAlumnos gestion) {
        System.out.println("\nRuta del archivo Excel (.xlsx).");
        System.out.print("Presione Enter para usar data/alumnos_prueba.xlsx: ");
        if (!entrada.hasNextLine()) {
            return;
        }
        String ruta = entrada.nextLine().trim();
        if (ruta.isEmpty()) {
            ruta = "data/alumnos_prueba.xlsx";
        }
        if (ruta.length() >= 2 && ruta.startsWith("\"") && ruta.endsWith("\"")) {
            ruta = ruta.substring(1, ruta.length() - 1);
        }

        try {
            gestion.importarDesdeExcel(ruta);
            System.out.println("\nArchivo leído: " + ruta);
            System.out.println("Objetos Alumno creados y almacenados en ArrayList<Alumno>: "
                    + gestion.cantidadAlumnos());
            for (String error : gestion.getErroresImportacion()) {
                System.out.println(error);
            }
            System.out.println();
            gestion.mostrarAlumnos();
        } catch (IOException | InvalidPathException e) {
            System.out.println("No se pudo importar el archivo: " + e.getMessage());
        }
    }

    private static void ordenarYMostrar(GestionAlumnos gestion,
                                        Comparator<Alumno> comparador, String titulo) {
        if (gestion.cantidadAlumnos() == 0) {
            gestion.mostrarAlumnos();
            return;
        }
        gestion.ordenar(comparador);
        System.out.println("\n" + titulo);
        gestion.mostrarAlumnos();
    }
}
