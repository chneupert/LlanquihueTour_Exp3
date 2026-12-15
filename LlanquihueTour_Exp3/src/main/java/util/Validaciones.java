package util;

/** Funciones de validación reutilizables. */
public final class Validaciones {
    private Validaciones() { }

    public static String texto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío");
        }
        return valor.trim();
    }
}
