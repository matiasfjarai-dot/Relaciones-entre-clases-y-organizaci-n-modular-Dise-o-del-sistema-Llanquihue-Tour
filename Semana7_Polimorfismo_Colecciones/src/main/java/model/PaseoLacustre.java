package model;

public class PaseoLacustre extends ServicioTuristico {
    private final String embarcacion;

    public PaseoLacustre(String codigo, String nombre, double precio, int duracionHoras, String embarcacion) {
        super(codigo, nombre, precio, duracionHoras);
        this.embarcacion = embarcacion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("[PASEO LACUSTRE] " + getNombre()
                + " | Código: " + getCodigo()
                + " | Embarcación: " + embarcacion
                + " | Duración: " + getDuracionHoras() + " horas"
                + " | Precio: $" + String.format("%.0f", getPrecio()));
    }
}
