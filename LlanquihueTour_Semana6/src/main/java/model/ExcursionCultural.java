package model;

/**
 * Servicio turístico especializado en visitas y experiencias culturales.
 */
public class ExcursionCultural extends ServicioTuristico {
    private String sitioCultural;
    private String nivelDificultad;

    public ExcursionCultural(String nombre, int duracionHoras,
                             String sitioCultural, String nivelDificultad) {
        super(nombre, duracionHoras);
        this.sitioCultural = sitioCultural;
        this.nivelDificultad = nivelDificultad;
    }

    public String getSitioCultural() {
        return sitioCultural;
    }

    public String getNivelDificultad() {
        return nivelDificultad;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Sitio cultural: " + sitioCultural
                + " | Dificultad: " + nivelDificultad;
    }
}
