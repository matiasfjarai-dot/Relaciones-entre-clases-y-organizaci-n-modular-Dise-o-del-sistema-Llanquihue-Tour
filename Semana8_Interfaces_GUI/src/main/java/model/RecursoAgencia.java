package model;

public abstract class RecursoAgencia implements Registrable {
    private final String codigo;
    private final String nombre;

    public RecursoAgencia(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
}
