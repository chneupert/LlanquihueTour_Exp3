package model;

import util.Validaciones;

public class ColaboradorExterno extends Persona implements Registrable {
    private final String servicio;

    public ColaboradorExterno(String rut, String nombre, String telefono, Direccion direccion, String servicio) {
        super(rut, nombre, telefono, direccion);
        this.servicio = Validaciones.texto(servicio, "servicio");
    }

    public String getServicio() { return servicio; }

    @Override
    public String mostrarResumen() {
        return "Colaborador externo: " + super.toString() + ", servicio: " + servicio;
    }
}
