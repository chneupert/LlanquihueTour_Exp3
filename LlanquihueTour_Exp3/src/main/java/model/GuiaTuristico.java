package model;

import util.Validaciones;

public class GuiaTuristico extends Persona implements Registrable {
    private final String idioma;

    public GuiaTuristico(String rut, String nombre, String telefono, Direccion direccion, String idioma) {
        super(rut, nombre, telefono, direccion);
        this.idioma = Validaciones.texto(idioma, "idioma");
    }

    public String getIdioma() { return idioma; }

    @Override
    public String mostrarResumen() {
        return "Guía turístico: " + super.toString() + ", idioma: " + idioma;
    }
}
