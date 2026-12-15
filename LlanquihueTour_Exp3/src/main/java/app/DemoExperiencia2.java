package app;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import model.Persona;
import service.CargadorPersonas;
import util.RegistroPersonas;

/** Ejecución principal de Llanquihue Tour, Experiencia 2. */
public class DemoExperiencia2 {
    public static void main(String[] args) {
        RegistroPersonas registro = new RegistroPersonas();
        Path archivo = args.length > 0 ? Path.of(args[0]) : Path.of("datos", "personas.csv");
        try {
            int cargados = new CargadorPersonas().cargar(archivo, registro);
            System.out.println("=== LLANQUIHUE TOUR - EXPERIENCIA 2 ===");
            System.out.println("Archivo: " + archivo.toAbsolutePath());
            System.out.println("Registros cargados: " + cargados);
            System.out.println("--- LISTADO GENERAL ---");
            for (Persona persona : registro.listar()) System.out.println(persona);

            System.out.println("--- BÚSQUEDA POR RUT ---");
            String rut = "11.111.111-1";
            Persona encontrada = registro.buscarPorRut(rut);
            System.out.println(encontrada == null ? "Sin resultados para " + rut : encontrada);

            System.out.println("--- FILTRO POR NOMBRE: 'a' ---");
            List<Persona> filtradas = registro.filtrarPorNombre("a");
            for (Persona persona : filtradas) System.out.println(persona);
            System.out.println("Total de coincidencias: " + filtradas.size());
        } catch (IOException ex) {
            System.err.println("No se pudo leer el archivo: " + archivo.toAbsolutePath());
            System.err.println("Detalle: " + ex.getMessage());
            System.err.println("Ejecute el proyecto desde la carpeta que contiene pom.xml, o indique una ruta como argumento.");
        }
    }
}
