# Llanquihue Tour - Semana 7

Actividad: Aplicando polimorfismo y colecciones genéricas.

## Qué incluye
- Jerarquía `ServicioTuristico` → `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`.
- Sobrescritura de `mostrarInformacion()` mediante `@Override`.
- `GestorServicios` administra una `List<ServicioTuristico>` con cinco servicios.
- Recorrido `for-each` invocando el método sobrescrito desde la referencia de la superclase.
- Paquetes `model`, `data` y `ui`.

## Ejecutar en IntelliJ IDEA
1. Abre la carpeta `Semana7_Polimorfismo_Colecciones` como proyecto Maven.
2. Comprueba que el SDK del proyecto sea Java 17.
3. Abre `src/main/java/ui/Main.java`.
4. Ejecuta `Main`.

También puedes ejecutar desde una terminal, dentro de esta carpeta:
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="ui.Main"
```
Si Maven no tiene configurado el plugin exec, ejecuta `ui.Main` directamente desde IntelliJ.

## Nota
Esta carpeta es una implementación autónoma para la semana 7. Si tu proyecto anterior ya tiene constructores o atributos diferentes, conserva esta versión como referencia y adapta los nombres/constructores al código existente antes de fusionarla.
