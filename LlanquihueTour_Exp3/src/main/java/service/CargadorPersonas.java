package service;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import model.Direccion;
import model.Empleado;
import model.Persona;
import util.RegistroPersonas;

/** Lee un CSV de campos simples separados por punto y coma. */
public class CargadorPersonas {
    public int cargar(Path archivo, RegistroPersonas registro) throws IOException {
        int agregados = 0;
        try (BufferedReader lector = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            String linea;
            int numeroLinea = 0;
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                if (linea.isBlank() || linea.stripLeading().startsWith("#")) continue;
                if (numeroLinea == 1 && linea.startsWith("tipo;")) continue;
                try {
                    String[] datos = linea.split(";", -1);
                    if (datos.length != 9) throw new IllegalArgumentException("Se esperan 9 campos");
                    Direccion direccion = new Direccion(datos[4], datos[5], datos[6], datos[7]);
                    Persona persona;
                    if (datos[0].equalsIgnoreCase("EMPLEADO")) {
                        String[] detalle = datos[8].split("\\|", -1);
                        if (detalle.length != 2) throw new IllegalArgumentException("Formato de empleado: cargo|sueldo");
                        persona = new Empleado(datos[1], datos[2], datos[3], direccion,
                                detalle[0], Integer.parseInt(detalle[1].trim()));
                    } else if (datos[0].equalsIgnoreCase("PERSONA")) {
                        if (!datos[8].isBlank()) throw new IllegalArgumentException("Detalle inesperado en persona");
                        persona = new Persona(datos[1], datos[2], datos[3], direccion);
                    } else {
                        throw new IllegalArgumentException("Tipo desconocido: " + datos[0]);
                    }
                    if (registro.agregar(persona)) agregados++;
                    else System.err.println("Aviso, línea " + numeroLinea + ": RUT duplicado " + persona.getRut());
                } catch (IllegalArgumentException ex) {
                    System.err.println("Aviso, línea " + numeroLinea + ": " + ex.getMessage());
                }
            }
        }
        return agregados;
    }
}
