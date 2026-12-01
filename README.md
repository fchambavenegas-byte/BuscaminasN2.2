# Buscaminas en Consola (Java - POO)

Proyecto final de la asignatura **Programación Orientada a Objetos** en la **Universidad Politécnica Salesiana (UPS)**. Implementa una versión en consola del juego Buscaminas sobre un tablero de `10x10` casillas con `10` minas aleatorias, aplicando arquitectura **MVC**, principios de **POO**, manejo de excepciones, persistencia binaria mediante serialización y pruebas con aserciones (`assert`).

## Arquitectura y Organización del Proyecto

El código está dividido en paquetes para separar responsabilidades y facilitar el mantenimiento:

* `model`: contiene las entidades y reglas del dominio (`Tablero`, `Casilla`, `Jugador` y la interfaz `Marcable`).
* `view`: gestiona la presentación en consola (`ConsolaVista`), dibujando el tablero cuadriculado y mostrando mensajes al usuario.
* `controller`: coordina el flujo de la partida, lee y valida entradas, maneja excepciones y ejecuta acciones de forma polimórfica (`JuegoController`, `AccionJuego`, `AccionDescubrir`, `AccionMarcar`, `AccionGuardar`).
* `persistence`: gestiona el guardado y carga binaria del estado de la partida (`GestorPartida` y `EstadoJuego` con `Serializable` y `serialVersionUID`).
* `exception`: define excepciones específicas del dominio (`CasillaYaDescubiertaException`).
* `testrunner`: contiene la suite de pruebas automatizadas (`EjecutorPruebas`) ejecutada con `assert`.
* `Main`: punto de entrada que ensambla la vista, el gestor de persistencia y el controlador.

## Requisitos Previos

* **JDK** compatible instalado (por ejemplo, JDK 21 o JDK 26).
* **IntelliJ IDEA** (o compilación/ejecución desde consola con `javac` y `java`).
* Git configurado para gestionar el repositorio en GitHub.

## Cómo Ejecutar el Proyecto

### Desde IntelliJ IDEA
1. Abre el proyecto en IntelliJ IDEA.
2. Para jugar: ejecuta la clase `Main`.
3. Para correr las pruebas con aserciones activadas: edita la configuración de ejecución de `testrunner.EjecutorPruebas` y agrega `-ea` en **VM options**, luego ejecuta la clase.

### Desde Consola (ejemplo general)
Asegúrate de incluir las carpetas de compilación/fuentes en el `classpath` y pasar `-ea` al ejecutar las pruebas:

```bash
java -ea -cp out/production/BuscaminasN2 testrunner.EjecutorPruebas