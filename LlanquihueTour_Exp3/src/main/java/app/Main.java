package app;

import data.GestorEntidades;
import java.io.IOException;
import java.nio.file.Path;
import javax.swing.SwingUtilities;
import model.*;
import service.CargadorPersonas;
import ui.VentanaPrincipal;
import util.RegistroPersonas;

public class Main {
    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new java.io.PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
        GestorEntidades gestor = new GestorEntidades();
        RegistroPersonas registro = new RegistroPersonas();
        try {
            new CargadorPersonas().cargar(Path.of("datos", "personas.csv"), registro);
            for (Persona persona : registro.listar()) gestor.agregar(persona);
        } catch (IOException ex) {
            System.err.println("No se pudo cargar el CSV: " + ex.getMessage());
        }
        Direccion direccion = new Direccion("Costanera", "100", "Llanquihue", "Los Lagos");
        gestor.agregar(new GuiaTuristico("15.555.555-5", "Pedro Silva", "+56955555555", direccion, "Español"));
        gestor.agregar(new Vehiculo("ABCD12", "Minibús", 12));
        gestor.agregar(new ColaboradorExterno("16.666.666-6", "Elena Torres", "+56966666666", direccion, "Fotografía"));
        System.out.println(gestor.mostrarEntidades());
        if (args.length == 0 || !args[0].equals("--consola")) {
            SwingUtilities.invokeLater(() -> new VentanaPrincipal(gestor).setVisible(true));
        }
    }
}
