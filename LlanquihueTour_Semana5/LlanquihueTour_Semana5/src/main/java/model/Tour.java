package model;

/** Entidad que representa un tour ofrecido por Llanquihue Tour. */
public class Tour {
    private String nombre;
    private String ubicacion;
    private int produccion;

    public Tour(String nombre, String ubicacion, int produccion) {
        setNombre(nombre);
        setUbicacion(ubicacion);
        setProduccion(produccion);
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre del tour no puede estar vacío.");
        this.nombre = nombre.trim();
    }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) {
        if (ubicacion == null || ubicacion.isBlank()) throw new IllegalArgumentException("La ubicación no puede estar vacía.");
        this.ubicacion = ubicacion.trim();
    }
    public int getProduccion() { return produccion; }
    public void setProduccion(int produccion) {
        if (produccion <= 0) throw new IllegalArgumentException("La producción debe ser un número positivo.");
        this.produccion = produccion;
    }
    @Override public String toString() {
        return String.format("Tour: %-26s | Ubicación: %-16s | Producción: %d", nombre, ubicacion, produccion);
    }
}
