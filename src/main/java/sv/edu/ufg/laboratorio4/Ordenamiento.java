package sv.edu.ufg.laboratorio4;

import java.util.ArrayList;
import java.util.Comparator;

public class Ordenamiento {
    public static void selectionSort(ArrayList<Alumno> alumnos,
                                     Comparator<Alumno> comparador) {
        for (int i = 0; i < alumnos.size() - 1; i++) {
            int posicionSeleccionada = i;

            // Se busca el alumno que debe ocupar la posición actual.
            for (int j = i + 1; j < alumnos.size(); j++) {
                if (comparador.compare(alumnos.get(j),
                        alumnos.get(posicionSeleccionada)) < 0) {
                    posicionSeleccionada = j;
                }
            }

            if (posicionSeleccionada != i) {
                Alumno temporal = alumnos.get(i);
                alumnos.set(i, alumnos.get(posicionSeleccionada));
                alumnos.set(posicionSeleccionada, temporal);
            }
        }
    }
}
