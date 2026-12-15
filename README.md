# Analizador Léxico y Sintáctico en Java (Proyecto de Compiladores Aeolos)

Implementación desde cero en **Java** de las primeras fases de un compilador (análisis léxico y sintáctico) para un lenguaje de control de comandos básicos (movimiento, tiempo y encendido/apagado).

> **Nota de contexto:** Este repositorio conserva el código original desarrollado durante mi formación en Ingeniería en Sistemas Computacionales, enfocado en comprender la teoría de autómatas, estructuras de datos dinámicas y validación gramatical sin depender de generadores externos.

---

## Características principales

* **Análisis Léxico manual:** Lectura de archivos carácter por carácter mediante flujos de entrada (`FileInputStream`) y validación contra una tabla de códigos ASCII permitidos.
* **Clasificación de Tokens:** Identificación automática de:
  * **Palabras Reservadas (`PR`):** `Inicio()`, `Fin()`, `Tiempo`, `Velocidad`, `Girar`, `Enciende`, `Apaga`.
  * **Expresiones numéricas (`Exp`):** Valores enteros encerrados entre paréntesis, por ejemplo `(10)`.
  * **Detección de errores léxicos (`Err`):** Reporte de caracteres no reconocidos o expresiones mal formadas.
* **Tabla de Símbolos dinámica:** Implementación propia de una lista simplemente enlazada (`clase elem`) para almacenar cada token, su número secuencial y su categoría.
* **Análisis Sintáctico:** Verificación de reglas gramaticales básicas, comprobando que cada instrucción de acción vaya seguida obligatoriamente de una expresión válida.

---

## Estructura del proyecto

* `Compilador.java`: Contiene el método `main`, la lógica de lectura de archivos, el autómata de reconocimiento léxico y el validador sintáctico.
* `elem.java`: Define el nodo de la lista enlazada utilizada como tabla de símbolos (`token`, `numero`, `tipo`, `siguiente`).

---

## Requisitos y ejecución

### Requisitos
* Java Development Kit (**JDK 8** o superior).

### Pasos para compilar y ejecutar

1. Clona este repositorio o descarga los archivos `.java` en una misma carpeta:
   ```bash
   git clone https://github.com
   cd tu-repositorio
   ```

2. Compila ambos archivos fuente:
   ```bash
   javac elem.java Compilador.java
   ```

3. Crea un archivo de texto de prueba (por ejemplo, `programa.txt`) con instrucciones válidas separadas por espacios o saltos de línea:
   ```text
   Inicio()
   Enciende (1)
   Velocidad (50)
   Girar (90)
   Tiempo (10)
   Apaga (0)
   Fin()
   ```

4. Ejecuta el programa e ingresa el nombre del archivo cuando te lo solicite:
   ```bash
   java Compilador
   ```

---

## Ejemplo de salida esperada

Al procesar el archivo de prueba anterior, la consola mostrará la tabla de tokens generada seguida de la validación sintáctica:

```text
Ingresa el nombre y la extencion del archivo para analizar su contenido:
programa.txt

1 Inicio() PR
2 Enciende PR
3 (1) Exp
4 Velocidad PR
5 (50) Exp
...

Sintaxis correcta
Sintaxis correcta
Sintaxis correcta
...
```

---

## Posibles mejoras futuras (Roadmap)
* Implementar la fase de **análisis semántico** y generación de código intermedio.
* Manejar expresiones sin espacios obligatorios entre la palabra reservada y los paréntesis (ej. `Tiempo(10)`).
* Sustituir la comparación de cadenas con operadores (`!=`) por `.equals()` y cerrar explícitamente los flujos de lectura (`try-with-resources`).
