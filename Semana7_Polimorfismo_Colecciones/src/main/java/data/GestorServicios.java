package data;

import java.util.ArrayList;
import java.util.List;
import model.ServicioTuristico;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;

public class GestorServicios {
    private final List<ServicioTuristico> servicios;

    public GestorServicios() {
        servicios = new ArrayList<>();
        cargarServiciosIniciales();
    }

    private void cargarServiciosIniciales() {
        servicios.add(new RutaGastronomica("RG-001", "Sabores del Lago", 35000, 4, "Cocina tradicional"));
        servicios.add(new PaseoLacustre("PL-001", "Navegación por Lago Llanquihue", 28000, 2, "Lancha turística"));
        servicios.add(new ExcursionCultural("EC-001", "Patrimonio de Frutillar", 22000, 3, "Teatro del Lago"));
        servicios.add(new RutaGastronomica("RG-002", "Ruta de la cerveza artesanal", 42000, 5, "Cervezas y gastronomía local"));
        servicios.add(new PaseoLacustre("PL-002", "Atardecer en el lago", 30000, 2, "Catamarán"));
    }

    public List<ServicioTuristico> getServicios() {
        return new ArrayList<>(servicios);
    }

    public void mostrarTodos() {
        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }
    }
}
