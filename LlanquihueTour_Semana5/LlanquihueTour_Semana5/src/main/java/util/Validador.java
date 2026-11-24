package util;

/** Métodos de validación reutilizables por los servicios de la aplicación. */
public final class Validador {
    private Validador() { }
    public static boolean esTextoValido(String texto) { return texto != null && !texto.isBlank(); }
    public static int convertirEnteroPositivo(String valor) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException("La producción está vacía.");
        int numero;
        try { numero = Integer.parseInt(valor.trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("La producción debe ser un número entero: " + valor, e); }
        if (numero <= 0) throw new IllegalArgumentException("La producción debe ser mayor que cero.");
        return numero;
    }
}
