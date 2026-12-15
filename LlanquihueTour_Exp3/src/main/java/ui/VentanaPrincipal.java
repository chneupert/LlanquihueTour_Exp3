package ui;

import data.GestorEntidades;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import model.*;

/** Ventana de registro y consulta de entidades. */
public class VentanaPrincipal extends JFrame {
    private final GestorEntidades gestor;
    private final JTextArea salida = new JTextArea(18, 75);

    public VentanaPrincipal(GestorEntidades gestor) {
        super("Llanquihue Tour - Experiencia 3");
        this.gestor = gestor;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel botones = new JPanel();
        for (String tipo : new String[]{"Guía turístico", "Vehículo", "Colaborador externo"}) {
            JButton boton = new JButton("Registrar " + tipo);
            boton.addActionListener(e -> registrar(tipo));
            botones.add(boton);
        }
        JButton actualizar = new JButton("Mostrar registros");
        actualizar.addActionListener(e -> mostrar());
        botones.add(actualizar);
        salida.setEditable(false);
        salida.setLineWrap(true);
        salida.setWrapStyleWord(true);
        add(botones, BorderLayout.NORTH);
        add(new JScrollPane(salida), BorderLayout.CENTER);
        mostrar();
        pack();
        setLocationRelativeTo(null);
    }

    private void mostrar() { salida.setText(gestor.mostrarEntidades()); }

    private void registrar(String tipo) {
        boolean vehiculo = tipo.equals("Vehículo");
        String[] campos = vehiculo ? new String[]{"Patente", "Modelo", "Capacidad"}
                : new String[]{"RUT", "Nombre", "Teléfono", "Calle", "Número", "Comuna", "Región",
                    tipo.equals("Guía turístico") ? "Idioma" : "Servicio"};
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField[] entradas = new JTextField[campos.length];
        for (int i = 0; i < campos.length; i++) {
            formulario.add(new JLabel(campos[i]));
            entradas[i] = new JTextField(18);
            formulario.add(entradas[i]);
        }
        while (JOptionPane.showConfirmDialog(this, formulario, "Registrar " + tipo,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) == JOptionPane.OK_OPTION) {
            try {
                String[] d = new String[entradas.length];
                for (int i = 0; i < d.length; i++) d[i] = entradas[i].getText();
                Registrable entidad;
                if (vehiculo) {
                    entidad = new Vehiculo(d[0], d[1], Integer.parseInt(d[2].trim()));
                } else {
                    Direccion direccion = new Direccion(d[3], d[4], d[5], d[6]);
                    entidad = tipo.equals("Guía turístico")
                            ? new GuiaTuristico(d[0], d[1], d[2], direccion, d[7])
                            : new ColaboradorExterno(d[0], d[1], d[2], direccion, d[7]);
                }
                gestor.agregar(entidad);
                mostrar();
                return;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese una capacidad numérica entera.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
