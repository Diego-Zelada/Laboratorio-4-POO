package sv.edu.ufg.laboratorio4;

import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

public class ComparadoresAlumno {
    public static final Comparator<Alumno> POR_CARNET = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno alumno1, Alumno alumno2) {
            return alumno1.getCarnet().compareToIgnoreCase(alumno2.getCarnet());
        }
    };

    public static final Comparator<Alumno> POR_APELLIDO = new Comparator<Alumno>() {
        private final Collator comparadorTexto = crearComparadorTexto();

        @Override
        public int compare(Alumno alumno1, Alumno alumno2) {
            return comparadorTexto.compare(alumno1.getApellido(), alumno2.getApellido());
        }
    };

    public static final Comparator<Alumno> POR_PROMEDIO = new Comparator<Alumno>() {
        @Override
        public int compare(Alumno alumno1, Alumno alumno2) {
            // Se invierte el orden para colocar primero el promedio mayor.
            return Double.compare(alumno2.getPromedio(), alumno1.getPromedio());
        }
    };

    private static Collator crearComparadorTexto() {
        Collator comparador = Collator.getInstance(Locale.forLanguageTag("es-SV"));
        comparador.setStrength(Collator.PRIMARY);
        return comparador;
    }
}
