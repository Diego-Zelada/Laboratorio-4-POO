# Laboratorio 4 - Gestión de alumnos

**Estudiante:** Diego Zelada  
**Carnet:** ZM100422  
**Materia:** Programación Orientada a Objetos y Estructuras de Datos

Para este laboratorio utilicé Java, Maven y Apache POI. El programa lee los datos de un archivo Excel, crea un objeto `Alumno` por cada registro válido y los guarda en un `ArrayList<Alumno>`. Después permite ordenarlos con `Comparator` y el algoritmo Selection Sort, que está implementado de forma manual.

## Requisitos

- JDK 17 o una versión superior.
- Apache NetBeans con soporte para proyectos Java con Maven.
- Conexión a Internet al compilar por primera vez, para que Maven descargue las dependencias del archivo `pom.xml`.

## Cómo abrir y ejecutar el proyecto en NetBeans

1. Descomprimir el archivo ZIP.
2. Abrir NetBeans y seleccionar **Archivo > Abrir proyecto**.
3. Buscar y abrir la carpeta `Laboratorio_4_Diego_Zelada`, que contiene el archivo `pom.xml`.
4. Comprobar que el proyecto tenga seleccionado un JDK 17 o superior. Hacer clic derecho sobre el proyecto y seleccionar **Limpiar y construir**. Esperar a que termine la descarga de las dependencias y la compilación.
5. Hacer clic derecho sobre el proyecto y seleccionar **Ejecutar**. La clase principal es `sv.edu.ufg.laboratorio4.Main`.
6. Escribir las opciones del menú en la ventana de salida de NetBeans y presionar Enter.

## Importar los alumnos

Incluí el archivo `data/alumnos_prueba.xlsx` con 15 registros ficticios para probar el funcionamiento.

Al iniciar el programa, seleccionar la opción **1**. Cuando solicite la ruta del Excel, presionar Enter para usar el archivo de prueba. También se puede escribir la ruta de otro archivo `.xlsx`.

El programa lee la primera hoja del libro. Su primera fila debe contener estos encabezados:

`carnet`, `nombre`, `apellido`, `edad`, `carrera`, `promedio`, `anioIngreso`.

La primera fila no se guarda como alumno. La edad y el año de ingreso deben ser enteros positivos, y el promedio debe ser un número mayor o igual a cero. Los campos de texto deben estar completos. Las filas vacías se saltan y las filas con datos inválidos se omiten mostrando un mensaje.

## Opciones del menú

1. Importar estudiantes desde Excel.
2. Mostrar estudiantes importados.
3. Ordenar por carnet de forma ascendente.
4. Ordenar por apellido de forma ascendente.
5. Ordenar por promedio de forma descendente.
6. Salir.

Primero se deben importar los alumnos. Después de cada ordenamiento se muestra la lista completa con el resultado. Si se vuelve a importar un archivo, la lista anterior se reemplaza por los nuevos registros.

## Ejecutar el archivo JAR

También incluí el programa compilado con sus dependencias. Para ejecutarlo, abrir una terminal dentro de la carpeta `Laboratorio_4_Diego_Zelada` y escribir:

```bash
java -jar target/laboratorio4-1.0.jar
```

Esta opción necesita Java 17 o superior. La terminal debe estar ubicada en la carpeta del proyecto para que el programa encuentre el Excel de prueba con su ruta predeterminada.

## Repositorio

https://github.com/Diego-Zelada/Laboratorio-4-POO

Los enlaces al tablero de GitHub Projects y al video de demostración se incluyen en `Enlaces.txt` cuando estén disponibles.
