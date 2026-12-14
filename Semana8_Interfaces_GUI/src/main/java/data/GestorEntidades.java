package data;

import java.util.ArrayList;
import java.util.List;
import model.Registrable;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;

public class GestorEntidades {
    private final ArrayList<Registrable> entidades = new ArrayList<>();

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    public List<Registrable> getEntidades() {
        return new ArrayList<>(entidades);
    }

    public String generarResumenes() {
        if (entidades.isEmpty()) {
            return "No hay entidades registradas.";
        }

        StringBuilder resultado = new StringBuilder();
        for (Registrable entidad : entidades) {
            resultado.append(entidad.mostrarResumen()).append("\n");

            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                resultado.append("  -> Tipo detectado: guía turístico; idiomas: ")
                         .append(guia.getIdiomas()).append("\n");
            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                resultado.append("  -> Tipo detectado: vehículo; patente: ")
                         .append(vehiculo.getPatente()).append("\n");
            } else if (entidad instanceof ColaboradorExterno) {
                resultado.append("  -> Tipo detectado: colaborador externo\n");
            }
            resultado.append("\n");
        }
        return resultado.toString();
    }
}
