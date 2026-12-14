package model;

public class RutaGastronomica extends ServicioTuristico {
    private final String tipoComida;

    public RutaGastronomica(String codigo, String nombre, double precio, int duracionHoras, String tipoComida) {
        super(codigo, nombre, precio, duracionHoras);
        this.tipoComida = tipoComida;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("[RUTA GASTRONÓMICA] " + getNombre()
                + " | Código: " + getCodigo()
                + " | Gastronomía: " + tipoComida
                + " | Duración: " + getDuracionHoras() + " horas"
                + " | Precio: $" + String.format("%.0f", getPrecio()));
    }
}
