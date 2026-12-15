package util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Persona;

/** Estructura propia reutilizable para gestionar personas sin RUT duplicado. */
public class RegistroPersonas {
    private final List<Persona> personas = new ArrayList<>();

    public boolean agregar(Persona persona) {
        if (persona == null || buscarPorRut(persona.getRut()) != null) return false;
        return personas.add(persona);
    }

    public Persona buscarPorRut(String rut) {
        if (rut == null) return null;
        for (Persona persona : personas) {
            if (persona.getRut().equalsIgnoreCase(rut.trim())) return persona;
        }
        return null;
    }

    public List<Persona> filtrarPorNombre(String texto) {
        List<Persona> resultado = new ArrayList<>();
        if (texto == null) return resultado;
        for (Persona persona : personas) {
            if (persona.getNombre().toLowerCase(java.util.Locale.ROOT)
                    .contains(texto.toLowerCase(java.util.Locale.ROOT).trim())) {
                resultado.add(persona);
            }
        }
        return resultado;
    }

    public List<Persona> listar() { return Collections.unmodifiableList(personas); }
    public int cantidad() { return personas.size(); }
}
