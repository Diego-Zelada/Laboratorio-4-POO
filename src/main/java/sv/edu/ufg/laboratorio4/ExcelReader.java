package sv.edu.ufg.laboratorio4;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Locale;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {
    private final ArrayList<String> errores = new ArrayList<>();
    private final DataFormatter formato = new DataFormatter(Locale.US);

    public ArrayList<Alumno> leer(String ruta) throws IOException {
        errores.clear();
        Path archivo = Path.of(ruta);
        if (archivo.getFileName() == null
                || !archivo.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".xlsx")) {
            throw new IOException("Debe seleccionar un archivo con extensión .xlsx.");
        }
        if (!Files.isRegularFile(archivo)) {
            throw new IOException("El archivo no existe: " + ruta);
        }

        ArrayList<Alumno> alumnos = new ArrayList<>();
        try (InputStream entrada = Files.newInputStream(archivo);
             Workbook libro = WorkbookFactory.create(entrada)) {
            if (libro.getNumberOfSheets() == 0) {
                throw new IOException("El libro no contiene hojas.");
            }

            Sheet hoja = libro.getSheetAt(0);
            FormulaEvaluator evaluador = libro.getCreationHelper().createFormulaEvaluator();
            int[] columnas = identificarColumnas(hoja.getRow(0), evaluador);

            // La fila cero contiene los encabezados; los registros comienzan en la fila uno.
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (filaVacia(fila, columnas, evaluador)) {
                    continue;
                }

                try {
                    String carnet = leerTexto(fila, columnas[0], evaluador, "carnet");
                    String nombre = leerTexto(fila, columnas[1], evaluador, "nombre");
                    String apellido = leerTexto(fila, columnas[2], evaluador, "apellido");
                    int edad = leerEntero(fila, columnas[3], evaluador, "edad");
                    String carrera = leerTexto(fila, columnas[4], evaluador, "carrera");
                    double promedio = leerNumero(fila, columnas[5], evaluador, "promedio");
                    int anioIngreso = leerEntero(fila, columnas[6], evaluador, "anioIngreso");

                    if (edad <= 0 || anioIngreso <= 0 || promedio < 0) {
                        throw new IllegalArgumentException("edad y año deben ser positivos; "
                                + "el promedio no puede ser negativo.");
                    }
                    Alumno alumno = new Alumno(carnet, nombre, apellido, edad,
                            carrera, promedio, anioIngreso);
                    alumnos.add(alumno);
                } catch (IllegalArgumentException e) {
                    errores.add("Fila " + (i + 1) + " omitida: " + e.getMessage());
                }
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw new IOException("El archivo Excel no se pudo interpretar: " + e.getMessage(), e);
        }
        return alumnos;
    }

    public ArrayList<String> getErrores() {
        return new ArrayList<>(errores);
    }

    private int[] identificarColumnas(Row encabezados, FormulaEvaluator evaluador)
            throws IOException {
        if (encabezados == null) {
            throw new IOException("La primera fila debe contener los encabezados.");
        }
        String[] campos = {"carnet", "nombre", "apellido", "edad", "carrera",
                "promedio", "anioingreso"};
        int[] columnas = new int[campos.length];

        for (int i = 0; i < campos.length; i++) {
            columnas[i] = -1;
            for (int j = 0; j < encabezados.getLastCellNum(); j++) {
                String titulo = normalizar(formato.formatCellValue(encabezados.getCell(j), evaluador));
                if (titulo.equals("anoingreso") || titulo.equals("anodeingreso")
                        || titulo.equals("aniodeingreso")) {
                    titulo = "anioingreso";
                }
                if (titulo.equals(campos[i])) {
                    columnas[i] = j;
                    break;
                }
            }
            if (columnas[i] == -1) {
                throw new IOException("Falta el encabezado: " + campos[i]);
            }
        }
        return columnas;
    }

    private String normalizar(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("[\\s_]", "")
                .toLowerCase(Locale.ROOT);
    }

    private boolean filaVacia(Row fila, int[] columnas, FormulaEvaluator evaluador) {
        if (fila == null) {
            return true;
        }
        for (int columna : columnas) {
            if (!formato.formatCellValue(fila.getCell(columna), evaluador).trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private String leerTexto(Row fila, int columna, FormulaEvaluator evaluador, String campo) {
        Cell celda = fila.getCell(columna, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (celda == null) {
            throw new IllegalArgumentException("el campo " + campo + " está vacío.");
        }
        CellValue valor = evaluador.evaluate(celda);
        if (valor == null || valor.getCellType() == CellType.ERROR
                || valor.getCellType() == CellType.BOOLEAN) {
            throw new IllegalArgumentException("el campo " + campo + " no es válido.");
        }
        String texto = formato.formatCellValue(celda, evaluador).trim();
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("el campo " + campo + " está vacío.");
        }
        return texto;
    }

    private double leerNumero(Row fila, int columna, FormulaEvaluator evaluador, String campo) {
        Cell celda = fila.getCell(columna, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (celda == null) {
            throw new IllegalArgumentException("el campo " + campo + " está vacío.");
        }
        CellValue valor = evaluador.evaluate(celda);
        double numero;
        if (valor != null && valor.getCellType() == CellType.NUMERIC
                && !DateUtil.isCellDateFormatted(celda)) {
            numero = valor.getNumberValue();
        } else if (valor != null && valor.getCellType() == CellType.STRING) {
            try {
                numero = Double.parseDouble(valor.getStringValue().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("el campo " + campo + " debe ser numérico.");
            }
        } else {
            throw new IllegalArgumentException("el campo " + campo + " debe ser numérico.");
        }
        if (!Double.isFinite(numero)) {
            throw new IllegalArgumentException("el campo " + campo + " no es un número válido.");
        }
        return numero;
    }

    private int leerEntero(Row fila, int columna, FormulaEvaluator evaluador, String campo) {
        double numero = leerNumero(fila, columna, evaluador, campo);
        if (numero != Math.rint(numero) || numero < Integer.MIN_VALUE || numero > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("el campo " + campo + " debe ser un entero válido.");
        }
        return (int) numero;
    }
}
