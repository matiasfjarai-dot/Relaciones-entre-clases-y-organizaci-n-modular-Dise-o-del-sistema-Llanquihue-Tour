# Llanquihue Tour - Semana 8

Actividad: Integrando interfaces, polimorfismo y estructuras dinámicas.

## Qué incluye
- Interfaz `Registrable` con el método `mostrarResumen()`.
- Superclase abstracta `RecursoAgencia`.
- Tres implementaciones concretas: `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`.
- `GestorEntidades` almacena distintos objetos en `ArrayList<Registrable>`.
- Recorrido polimórfico y diferenciación mediante `instanceof`.
- GUI con `JOptionPane` para ingresar guías y vehículos, y listar resúmenes.
- Paquetes `model`, `data` y `ui`.

## Ejecutar
1. Abre `Semana8_Interfaces_GUI` como proyecto Maven en IntelliJ IDEA.
2. Configura Java 17 como SDK.
3. Ejecuta `ui.Main`.
4. En el menú, registra al menos un guía y un vehículo; luego selecciona “Mostrar entidades”.

La interfaz usa ventanas emergentes de Swing (`JOptionPane`), por lo que debes ejecutarla en un entorno de escritorio.

## Guion del video (máximo 6 minutos)
**0:00–0:35 | Presentación**
“Hola, presentaré la evolución del sistema Llanquihue Tour. En esta semana incorporé una interfaz común para registrar diferentes entidades de la agencia y una interfaz gráfica sencilla.”

**0:35–1:35 | Interfaz y jerarquía**
“En el paquete model está la interfaz Registrable, que declara mostrarResumen(). La clase abstracta RecursoAgencia implementa el contrato y concentra código y nombre. GuiaTuristico, Vehiculo y ColaboradorExterno heredan de ella y personalizan mostrarResumen().”

**1:35–2:35 | Colección y polimorfismo**
“En data, GestorEntidades mantiene un ArrayList<Registrable>. Esto permite guardar objetos de clases distintas en una misma colección. Al recorrerla, llamo mostrarResumen() desde la referencia Registrable.”

**2:35–3:25 | instanceof**
“También utilizo instanceof para reconocer si cada elemento es un GuiaTuristico, Vehiculo o ColaboradorExterno y mostrar un dato particular de ese tipo.”

**3:25–5:20 | Demostración de la GUI**
“Ahora ejecuto Main. Registraré un guía, por ejemplo código G-01, nombre Ana Pérez e idiomas Español e Inglés. Después registraré un vehículo, código V-01, nombre Van turismo, patente AB-CD-12 y capacidad 8. Finalmente seleccionaré Mostrar entidades para comprobar los resúmenes y la clasificación por tipo.”

**5:20–5:50 | Cierre**
“Con esto demuestro la interfaz, la herencia, el polimorfismo, la colección dinámica, el uso de instanceof y el ingreso y visualización mediante GUI. Gracias.”

## Antes de grabar
- Ejecuta el programa y comprueba que las ventanas se vean correctamente.
- Registra un guía y un vehículo para que la demostración cubra dos tipos distintos.
- Muestra brevemente el código de `Registrable`, las clases concretas y `GestorEntidades`.
- Mantén el video dentro de los 6 minutos y súbelo a Kaltura/AVA según las instrucciones.
