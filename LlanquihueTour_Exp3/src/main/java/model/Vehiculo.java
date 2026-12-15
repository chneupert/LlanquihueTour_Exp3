package model;

import util.Validaciones;

public class Vehiculo implements Registrable {
    private final String patente;
    private final String modelo;
    private final int capacidad;

    public Vehiculo(String patente, String modelo, int capacidad) {
        this.patente = Validaciones.texto(patente, "patente").toUpperCase(java.util.Locale.ROOT);
        this.modelo = Validaciones.texto(modelo, "modelo");
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
    }

    public String getPatente() { return patente; }
    public int getCapacidad() { return capacidad; }

    @Override
    public String mostrarResumen() {
        return "Vehículo: " + patente + ", modelo: " + modelo + ", capacidad: " + capacidad;
    }
}
