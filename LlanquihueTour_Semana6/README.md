# Llanquihue Tour – Semana 6
## Jerarquías de clases con herencia simple

### Objetivo
Implementar una jerarquía de clases para representar servicios turísticos de Llanquihue Tour, reutilizando atributos y comportamientos comunes mediante herencia simple en Java.

### Contenidos aplicados
- **Herencia simple:** `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural` heredan de `ServicioTuristico` mediante `extends`.
- **Reutilización del constructor:** cada subclase utiliza `super(...)` para inicializar los atributos comunes.
- **Sobrescritura:** cada subclase implementa `toString()` con `@Override`, incorporando sus propios atributos y la información heredada.
- **Polimorfismo:** la clase `ServicioTuristicoData` almacena objetos de distintas subclases en una lista de tipo `ServicioTuristico`.

### Estructura del proyecto
```text
LlanquihueTour_Semana6/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            ├── model/
            │   ├── ServicioTuristico.java
            │   ├── RutaGastronomica.java
            │   ├── PaseoLacustre.java
            │   └── ExcursionCultural.java
            ├── data/
            │   └── ServicioTuristicoData.java
            └── ui/
                └── Main.java
```

### Descripción de las clases
- `ServicioTuristico`: superclase con los atributos comunes `nombre` y `duracionHoras`.
- `RutaGastronomica`: especializa el servicio con `tipoCocina` y `numeroDegustaciones`.
- `PaseoLacustre`: especializa el servicio con `tipoEmbarcacion` y `incluyeGuia`.
- `ExcursionCultural`: especializa el servicio con `sitioCultural` y `nivelDificultad`.
- `ServicioTuristicoData`: entrega una lista de ejemplo con los distintos servicios.
- `Main`: ejecuta el programa y muestra los servicios en consola.

### Cómo ejecutar
1. Abrir esta carpeta como proyecto Maven en IntelliJ IDEA.
2. Verificar que el proyecto use JDK 17.
3. Abrir `src/main/java/ui/Main.java`.
4. Ejecutar el método `main`.

### Resultado esperado
La consola muestra tres servicios turísticos. Cada uno presenta los atributos comunes heredados y los atributos particulares de su subclase.

### Ejemplo de salida
```text
=== LLANQUIHUE TOUR | SERVICIOS DISPONIBLES ===

Servicio: Ruta gastronómica por Puerto Varas | Duración: 3 horas | Tipo de cocina: Tradicional sureña | Degustaciones: 4
Servicio: Navegación por el lago Llanquihue | Duración: 2 horas | Embarcación: Catamarán | Incluye guía: Sí
Servicio: Recorrido cultural por Frutillar | Duración: 4 horas | Sitio cultural: Teatro del Lago | Dificultad: Baja

Total de servicios: 3
```

### Autor
Proyecto académico – Semana 6.
