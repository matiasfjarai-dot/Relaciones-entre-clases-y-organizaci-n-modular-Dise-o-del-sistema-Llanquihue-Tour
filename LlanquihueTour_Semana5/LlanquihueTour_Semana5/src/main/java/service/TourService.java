package service;

import model.Tour;
import util.ArchivoUtil;
import util.Validador;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Contiene la lógica de negocio y administra la colección de tours. */
public class TourService {
    private final ArrayList<Tour> tours = new ArrayList<>();

    public ArrayList<Tour> cargarDesdeArchivo(String nombreArchivo) {
        tours.clear();
        int numeroLinea = 0;
        try (BufferedReader lector = ArchivoUtil.abrirRecurso(nombreArchivo)) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                if (linea.isBlank()) continue;
                try {
                    String[] campos = linea.split(";", -1);
                    if (campos.length != 3) throw new IllegalArgumentException("Se esperaban 3 campos separados por punto y coma.");
                    if (!Validador.esTextoValido(campos[0]) || !Validador.esTextoValido(campos[1]))
                        throw new IllegalArgumentException("El nombre y la ubicación son obligatorios.");
                    int produccion = Validador.convertirEnteroPositivo(campos[2]);
                    tours.add(new Tour(campos[0], campos[1], produccion));
                } catch (IllegalArgumentException e) {
                    System.out.println("Registro omitido en línea " + numeroLinea + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("No fue posible cargar el archivo: " + e.getMessage());
        }
        return new ArrayList<>(tours);
    }
    public List<Tour> obtenerTodos() { return new ArrayList<>(tours); }
    public List<Tour> filtrarPorProduccionMayorA(int minimo) {
        ArrayList<Tour> resultado = new ArrayList<>();
        for (Tour tour : tours) if (tour.getProduccion() > minimo) resultado.add(tour);
        return resultado;
    }
    public int calcularProduccionTotal() {
        int total = 0;
        for (Tour tour : tours) total += tour.getProduccion();
        return total;
    }
}
