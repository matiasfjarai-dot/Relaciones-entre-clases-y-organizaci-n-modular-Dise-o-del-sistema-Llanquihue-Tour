package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

/**
 * Proporciona datos de ejemplo para probar los servicios turísticos.
 */
public class ServicioTuristicoData {

    public static List<ServicioTuristico> obtenerServicios() {
        List<ServicioTuristico> servicios = new ArrayList<>();

        servicios.add(new RutaGastronomica(
                "Ruta gastronómica por Puerto Varas",
                3,
                "Tradicional sureña",
                4
        ));

        servicios.add(new PaseoLacustre(
                "Navegación por el lago Llanquihue",
                2,
                "Catamarán",
                true
        ));

        servicios.add(new ExcursionCultural(
                "Recorrido cultural por Frutillar",
                4,
                "Teatro del Lago",
                "Baja"
        ));

        return servicios;
    }
}
