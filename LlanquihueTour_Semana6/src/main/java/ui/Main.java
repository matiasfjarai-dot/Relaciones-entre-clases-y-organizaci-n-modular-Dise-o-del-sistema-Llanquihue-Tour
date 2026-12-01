package ui;

import data.ServicioTuristicoData;
import model.ServicioTuristico;

import java.util.List;

/**
 * Punto de entrada del programa Llanquihue Tour - Semana 6.
 */
public class Main {

    public static void main(String[] args) {
        List<ServicioTuristico> servicios = ServicioTuristicoData.obtenerServicios();

        System.out.println("=== LLANQUIHUE TOUR | SERVICIOS DISPONIBLES ===");
        System.out.println();

        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio);
        }

        System.out.println();
        System.out.println("Total de servicios: " + servicios.size());
    }
}
