package model;

/**
 * Servicio turístico especializado en paseos por lagos.
 */
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;
    private boolean incluyeGuia;

    public PaseoLacustre(String nombre, int duracionHoras,
                         String tipoEmbarcacion, boolean incluyeGuia) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
        this.incluyeGuia = incluyeGuia;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public boolean isIncluyeGuia() {
        return incluyeGuia;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Embarcación: " + tipoEmbarcacion
                + " | Incluye guía: " + (incluyeGuia ? "Sí" : "No");
    }
}
