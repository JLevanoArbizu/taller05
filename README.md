# Taller 05 - Automatización Mobile (Serenity BDD + Appium)

## 🚀 Ejecución de Pruebas (Comandos Rápidos)

Para ejecutar las pruebas localmente, asegúrate de tener el servidor de Appium corriendo y utiliza los siguientes comandos según el módulo:

* **Para la aplicación WhenDo (Gestión de Tareas):**
    ```bash
    gradle cucumber -PtestSuite=@whendo
    ```
![Ejecución de Appium](img/whendo.gif)
    

* **Para la aplicación Calculadora (Operaciones Básicas):**
    ```bash
    gradle cucumber -PtestSuite=@tallerCinco
    ```

---
 ![Ejecución de Appium](img/calculadora.gif)

### Desarrollo del Taller (Puntos Clave)

## 1. Crear un repositorio GitHub
Se ha configurado este repositorio bajo el nombre **taller5**, vinculando el código fuente desarrollado en Java y gestionando el historial de versiones con Git. Se realizó la limpieza de archivos de configuración previos para asegurar un entorno de trabajo propio.

## 2. Realizar un Test Case usando Serenity-Appium
Se implementaron escenarios de prueba automatizados utilizando el patrón de diseño Screenplay y Cucumber. Los archivos de características (`.feature`) se encuentran en la ruta `src/test/resources/features/`:
* **WhenDo**: Pruebas de creación de tareas con título y notas, y validación de eliminación.
* **Calculadora**: Pruebas de lógica aritmética (Suma, Resta, Multiplicación y División).

## 3. Ejecutar el test localmente
Las pruebas se ejecutan sobre emuladores Android utilizando Gradle como herramienta de construcción. El sistema utiliza los tags `@whendo` y `@tallerCinco` para filtrar la ejecución de los escenarios específicos a través de la línea de comandos.

## 4. Generar el reporte
Al finalizar la ejecución, Serenity BDD genera automáticamente documentación viva con los resultados detallados de cada paso.
* **Ruta del reporte:** `target/JBGROUP`

---

