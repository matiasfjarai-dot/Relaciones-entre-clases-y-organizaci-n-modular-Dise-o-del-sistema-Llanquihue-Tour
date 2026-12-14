package ui;

import data.GestorEntidades;
import model.GuiaTuristico;
import model.Vehiculo;

import javax.swing.JOptionPane;

public class Main {
    private static final GestorEntidades gestor = new GestorEntidades();

    public static void main(String[] args) {
        boolean continuar = true;

        while (continuar) {
            String opcion = JOptionPane.showInputDialog(
                    null,
                    "LLANQUIHUE TOUR - GESTIÓN DE ENTIDADES\n\n"
                    + "1. Registrar guía turístico\n"
                    + "2. Registrar vehículo\n"
                    + "3. Mostrar entidades registradas\n"
                    + "4. Salir\n\n"
                    + "Selecciona una opción:",
                    "Menú principal",
                    JOptionPane.QUESTION_MESSAGE);

            if (opcion == null || opcion.equals("4")) {
                continuar = false;
            } else {
                switch (opcion) {
                    case "1" -> registrarGuia();
                    case "2" -> registrarVehiculo();
                    case "3" -> mostrarEntidades();
                    default -> JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            }
        }
        JOptionPane.showMessageDialog(null, "Sistema finalizado.");
    }

    private static void registrarGuia() {
        String codigo = pedirTexto("Código del guía:");
        if (codigo == null) return;
        String nombre = pedirTexto("Nombre del guía:");
        if (nombre == null) return;
        String idiomas = pedirTexto("Idiomas que habla (ej.: Español e Inglés):");
        if (idiomas == null) return;

        gestor.agregarEntidad(new GuiaTuristico(codigo, nombre, idiomas));
        JOptionPane.showMessageDialog(null, "Guía registrado correctamente.");
    }

    private static void registrarVehiculo() {
        String codigo = pedirTexto("Código del vehículo:");
        if (codigo == null) return;
        String nombre = pedirTexto("Nombre o modelo del vehículo:");
        if (nombre == null) return;
        String patente = pedirTexto("Patente:");
        if (patente == null) return;
        String capacidadTexto = pedirTexto("Capacidad de pasajeros:");
        if (capacidadTexto == null) return;

        try {
            int capacidad = Integer.parseInt(capacidadTexto.trim());
            if (capacidad <= 0) {
                JOptionPane.showMessageDialog(null, "La capacidad debe ser mayor que cero.");
                return;
            }
            gestor.agregarEntidad(new Vehiculo(codigo, nombre, patente, capacidad));
            JOptionPane.showMessageDialog(null, "Vehículo registrado correctamente.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa una capacidad numérica válida.");
        }
    }

    private static String pedirTexto(String mensaje) {
        String valor = JOptionPane.showInputDialog(null, mensaje);
        if (valor == null) return null;
        if (valor.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El campo no puede quedar vacío.");
            return null;
        }
        return valor.trim();
    }

    private static void mostrarEntidades() {
        String resumen = gestor.generarResumenes();
        System.out.println("=== ENTIDADES REGISTRADAS ===");
        System.out.println(resumen);
        JOptionPane.showMessageDialog(null, resumen, "Resumen de entidades",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
