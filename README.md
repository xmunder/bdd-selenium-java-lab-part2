# Laboratorio BDD con Selenium + Java Parte 2

**Autor:** Cristian Camilo Gómez Fernández

## Que se hizo en el laboratorio?

En este laboratorio se continuo la automatizacion de pruebas funcionales usando BDD con Cucumber, Selenium y Java. La idea fue construir escenarios reales sobre la pagina de practica *The Internet*, organizando el proyecto con una estructura clara de `features`, `steps` y `runners`.

Durante el desarrollo se configuro el proyecto Maven para trabajar con Java 17, se preparo la ejecucion de pruebas con Selenium remoto y se implementaron nuevos escenarios para validar distintos comportamientos de la interfaz web.

## Dependencias principales

Las dependencias principales del proyecto son:

- Selenium Java
- Cucumber Java
- Cucumber JUnit
- Cucumber PicoContainer
- JUnit
- Maven Surefire Plugin

## Escenarios implementados

En esta segunda parte del laboratorio se implementaron los siguientes escenarios:

- **Horizontal Slider:** valida que el valor cambie correctamente al mover el control hacia la derecha y hacia la izquierda.
- **Checkboxes:** valida el estado inicial de los checkboxes y comprueba que su estado cambie al hacer clic.
- **Drag and Drop:** valida que las columnas cambien de posicion despues de realizar la accion de arrastrar y soltar.

## Como ejecutar

1. Abrir el proyecto dentro del contenedor de desarrollo o en un entorno que tenga Java 17 y Maven instalados.
2. Asegurarse de que Selenium este disponible en la URL configurada por la variable `SELENIUM_REMOTE_URL`.
3. Entrar a la carpeta del proyecto Java:

```bash
cd bdd-java
```

4. Ejecutar todas las pruebas:

```bash
mvn test
```

## Reportes

La ejecucion de las pruebas genera la salida en consola a traves de Cucumber y los resultados de Maven quedan disponibles dentro de la carpeta `target`.

Si deseas revisar los reportes generados, puedes consultar los archivos creados por Maven en:

```text
bdd-java/target/
```

### Evidencia de reportes

Aqui puedes adjuntar una imagen con el resultado de los reportes generados:

![Resultado de los reportes](https://i.ibb.co/TMf5LSYD/cucumber.png)
