package app;

import model.Tour;
import service.TourService;
import java.util.List;

/** Punto de entrada de Llanquihue Tour – Semana 5. */
public class Main {
    public static void main(String[] args) {
        TourService servicio = new TourService();
        System.out.println("==============================================");
        System.out.println("       SISTEMA DE GESTIÓN LLANQUIHUE TOUR");
        System.out.println("                  SEMANA 5");
        System.out.println("==============================================");
        List<Tour> tours = servicio.cargarDesdeArchivo("tours.csv");
        System.out.println("\n1. TOURS CARGADOS DESDE ARCHIVO EXTERNO");
        mostrarTours(tours);
        System.out.println("\n2. TOURS CON PRODUCCIÓN SUPERIOR A 1000");
        mostrarTours(servicio.filtrarPorProduccionMayorA(1000));
        System.out.println("\n3. RESUMEN");
        System.out.println("Cantidad de tours cargados: " + tours.size());
        System.out.println("Producción total: " + servicio.calcularProduccionTotal());
        System.out.println("\nProceso finalizado correctamente.");
    }
    private static void mostrarTours(List<Tour> lista) {
        if (lista.isEmpty()) { System.out.println("No hay tours para mostrar."); return; }
        for (Tour tour : lista) System.out.println(tour);
    }
}
