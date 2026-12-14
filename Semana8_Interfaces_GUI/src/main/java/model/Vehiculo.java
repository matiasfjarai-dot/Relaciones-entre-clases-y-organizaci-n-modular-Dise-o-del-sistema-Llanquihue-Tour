package model;

public class Vehiculo extends RecursoAgencia {
    private final String patente;
    private final int capacidad;

    public Vehiculo(String codigo, String nombre, String patente, int capacidad) {
        super(codigo, nombre);
        this.patente = patente;
        this.capacidad = capacidad;
    }

    public String getPatente() { return patente; }
    public int getCapacidad() { return capacidad; }

    @Override
    public String mostrarResumen() {
        return "VEHÍCULO | Código: " + getCodigo()
                + " | Nombre: " + getNombre()
                + " | Patente: " + patente + " | Capacidad: " + capacidad + " pasajeros";
    }
}
