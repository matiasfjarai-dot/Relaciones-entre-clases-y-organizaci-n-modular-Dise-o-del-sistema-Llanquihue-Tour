package util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/** Utilidad reutilizable para abrir archivos incluidos en resources. */
public final class ArchivoUtil {
    private ArchivoUtil() { }
    public static BufferedReader abrirRecurso(String nombreRecurso) throws IOException {
        if (nombreRecurso == null || nombreRecurso.isBlank()) throw new IllegalArgumentException("Debe indicar el nombre del recurso.");
        InputStream recurso = ArchivoUtil.class.getClassLoader().getResourceAsStream(nombreRecurso);
        if (recurso == null) throw new IOException("No se encontró el archivo: " + nombreRecurso);
        return new BufferedReader(new InputStreamReader(recurso, StandardCharsets.UTF_8));
    }
}
