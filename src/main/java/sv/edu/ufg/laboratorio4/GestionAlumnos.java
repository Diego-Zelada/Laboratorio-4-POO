package sv.edu.ufg.laboratorio4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class GestionAlumnos {
    private ArrayList<Alumno> alumnos;
    private final ExcelReader lectorExcel;

    public GestionAlumnos() {
        alumnos = new ArrayList<>();
        lectorExcel = new ExcelReader();
    }

    public void importarDesdeExcel(String ruta) throws IOException {
        // Se sustituye la lista únicamente cuando termina la lectura del archivo.
        ArrayList<Alumno> importados = lectorExcel.leer(ruta);
        alumnos = importados;
    }

    public ArrayList<Alumno> getAlumnos() {
        return new ArrayList<>(alumnos);
    }

    public ArrayList<String> getErroresImportacion() {
        return lectorExcel.getErrores();
    }

    public int cantidadAlumnos() {
        return alumnos.size();
    }

    public void ordenar(Comparator<Alumno> comparador) {
        Ordenamiento.selectionSort(alumnos, comparador);
    }

    public void mostrarAlumnos() {
        if (alumnos.isEmpty()) {
            System.out.println("No hay estudiantes importados. Utilice primero la opción 1.");
            return;
        }

        System.out.printf("%-12s %-12s %-14s %4s  %-35s %8s %11s%n",
                "Carnet", "Nombre", "Apellido", "Edad", "Carrera", "Promedio", "Año ingreso");
        System.out.println("-".repeat(105));
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
        System.out.println("Total de estudiantes: " + alumnos.size());
    }
}
