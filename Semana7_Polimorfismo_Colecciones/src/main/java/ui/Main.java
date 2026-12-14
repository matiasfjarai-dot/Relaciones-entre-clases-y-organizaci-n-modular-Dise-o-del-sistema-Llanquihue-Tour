package ui;

import data.GestorServicios;

public class Main {
    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();

        System.out.println("======================================");
        System.out.println("       LLANQUIHUE TOUR - SERVICIOS");
        System.out.println("======================================");
        System.out.println("Servicios registrados: " + gestor.getServicios().size());
        System.out.println();

        // Polimorfismo: cada referencia es ServicioTuristico,
        // pero se ejecuta la versión sobrescrita según el objeto real.
        gestor.mostrarTodos();
    }
}
