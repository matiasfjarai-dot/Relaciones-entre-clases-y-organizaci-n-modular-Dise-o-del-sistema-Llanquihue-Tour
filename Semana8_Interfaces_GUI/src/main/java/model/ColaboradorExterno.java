package model;

public class ColaboradorExterno extends RecursoAgencia {
    private final String especialidad;

    public ColaboradorExterno(String codigo, String nombre, String especialidad) {
        super(codigo, nombre);
        this.especialidad = especialidad;
    }

    @Override
    public String mostrarResumen() {
        return "COLABORADOR EXTERNO | Código: " + getCodigo()
                + " | Nombre: " + getNombre() + " | Especialidad: " + especialidad;
    }
}
