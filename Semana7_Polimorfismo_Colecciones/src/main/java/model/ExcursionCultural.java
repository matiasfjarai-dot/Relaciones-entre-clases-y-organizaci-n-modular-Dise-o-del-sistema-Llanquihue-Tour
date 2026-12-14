package model;

public class ExcursionCultural extends ServicioTuristico {
    private final String lugarCultural;

    public ExcursionCultural(String codigo, String nombre, double precio, int duracionHoras, String lugarCultural) {
        super(codigo, nombre, precio, duracionHoras);
        this.lugarCultural = lugarCultural;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("[EXCURSIÓN CULTURAL] " + getNombre()
                + " | Código: " + getCodigo()
                + " | Lugar: " + lugarCultural
                + " | Duración: " + getDuracionHoras() + " horas"
                + " | Precio: $" + String.format("%.0f", getPrecio()));
    }
}
