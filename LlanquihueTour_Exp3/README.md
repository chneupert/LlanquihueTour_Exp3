# LlanquihueTour_Exp3

## Autor del proyecto

- **Nombre completo:** Christian Neupert
- **Sección:** [Completar]
- **Carrera:** Ingeniería en Informática
- **Sede:** [Completar]

## Descripción general del sistema

Proyecto de Desarrollo Orientado a Objetos I, Experiencia 3 (Semana 8). Amplía la aplicación de Llanquihue Tour con una interfaz común, herencia, polimorfismo, colecciones dinámicas y una interfaz gráfica Swing para registrar y visualizar guías turísticos, vehículos y colaboradores externos.

## Estructura general del proyecto

```text
src/main/java/
├── app/      Main y DemoExperiencia2
├── model/    Persona, Empleado, Direccion, Registrable,
│             GuiaTuristico, Vehiculo, ColaboradorExterno
├── data/     GestorEntidades
├── ui/       VentanaPrincipal
├── service/  CargadorPersonas
└── util/     Validaciones y RegistroPersonas
datos/        personas.csv
pom.xml
```

`Persona` es la superclase de `Empleado`, `GuiaTuristico` y `ColaboradorExterno`. `Registrable` define `mostrarResumen()`. `GestorEntidades` almacena objetos en un `ArrayList<Registrable>` y usa `instanceof` para contar guías, colaboradores y plazas de transporte. La GUI permite registrar los tres tipos nuevos y visualizar los resultados. Se rechazan textos vacíos, capacidades no positivas y RUT o patentes duplicados (no se calcula el dígito verificador del RUT).

## Instrucciones para clonar y ejecutar el proyecto

1. Clonar el repositorio desde GitHub mediante la opción Code o descargar el ZIP.
2. Abrir la carpeta que contiene `pom.xml` en Apache NetBeans (File > Open Project).
3. Utilizar JDK 17 o superior y mantener `datos/personas.csv` en la carpeta del proyecto.
4. Ejecutar Run Project (F6), con `app.Main` como clase principal.
5. Utilizar los botones para registrar entidades y visualizar los datos.

Los registros nuevos permanecen en memoria durante la ejecución; no se guardan en el CSV. Los avisos de RUT duplicado y sueldo negativo del CSV original son intencionales. La demostración de búsqueda y filtrado de Experiencia 2 se conserva en `app.DemoExperiencia2`, ejecutable mediante Run File.

## Crear un JAR ejecutable

Seleccionar Clean and Build en NetBeans. Desde la carpeta del proyecto:

```bash
java -jar target/LlanquihueTour_Exp3-1.0-SNAPSHOT.jar
```

Para ejecutar únicamente la demostración por consola, agregar `--consola` al final del comando.
