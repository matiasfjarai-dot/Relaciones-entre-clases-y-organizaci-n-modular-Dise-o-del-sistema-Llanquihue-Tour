package model;

/**
 * Servicio turístico especializado en experiencias gastronómicas.
 */
public class RutaGastronomica extends ServicioTuristico {
    private String tipoCocina;
    private int numeroDegustaciones;

    public RutaGastronomica(String nombre, int duracionHoras,
                            String tipoCocina, int numeroDegustaciones) {
        super(nombre, duracionHoras);
        this.tipoCocina = tipoCocina;
        this.numeroDegustaciones = numeroDegustaciones;
    }

    public String getTipoCocina() {
        return tipoCocina;
    }

    public int getNumeroDegustaciones() {
        return numeroDegustaciones;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Tipo de cocina: " + tipoCocina
                + " | Degustaciones: " + numeroDegustaciones;
    }
}
