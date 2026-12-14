package model;

public abstract class ServicioTuristico {
    private final String codigo;
    private final String nombre;
    private final double precio;
    private final int duracionHoras;

    public ServicioTuristico(String codigo, String nombre, double precio, int duracionHoras) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.duracionHoras = duracionHoras;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getDuracionHoras() { return duracionHoras; }

    public abstract void mostrarInformacion();
}
