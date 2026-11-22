# ☕ ProgramandoAndoJava — Guía de Aprendizaje 1

Repositorio con la solución de los ejercicios prácticos de lógica básica, estructuras condicionales, ciclos y arreglos en **Java**, desarrollados para el programa de **Análisis y Desarrollo de Software** (Proyecto: *Construcción de Software con Persistencia Local*).

---

## 📋 Información del Proyecto

* **Competencia:** Desarrollar aplicaciones de escritorio con interfaces interactivas y manejo de bases de datos relacionales.
* **Resultado de Aprendizaje:** Implementar estructuras condicionales y ciclos en Java para resolver problemas de lógica básica.
* **Tecnologías:** Java (JDK 21 LTS), `javax.swing.JOptionPane` (interfaz gráfica de cuadros de diálogo), Visual Studio Code.

---

## 🛠️ Requisitos e Instalación

1. **Java Development Kit (JDK 21 LTS):** Descargar e instalar desde [Oracle](https://www.oracle.com/java/technologies/downloads/) o [Eclipse Adoptium (Temurin)](https://adoptium.net/).
2. **Variable de Entorno:** Configurar `JAVA_HOME` apuntando a la ruta de instalación del JDK y añadir `%JAVA_HOME%\bin` al `Path` del sistema.
3. **IDE Recomendado:** Visual Studio Code con el paquete *Extension Pack for Java*.

Para verificar la instalación en terminal:
```bash
java -version
javac -version
```
## 📂 Estructura de Ejercicios (`src/Guia1`)

Todos los ejercicios han sido implementados utilizando cuadros de diálogo interactivos con **`JOptionPane`** (`showInputDialog` y `showMessageDialog`) para una experiencia de usuario visual.

### 🔹 Parte 1: Estructuras Condicionales (`GA3-AA1-EV02`)
| # | Clase | Descripción | Nivel |
| :-: | :--- | :--- | :---: |
| **01** | `Ejercicio1` | Determina si un número entero es positivo, negativo o cero (`if - else if - else`). | Básico |
| **02** | `Ejercicio2` | Evalúa si un número entero es par o impar usando el operador módulo (`%`). | Básico |
| **03** | `Ejercicio3` | Control de acceso según edad (`>= 18` permitido, menor denegado, negativa inválida). | Básico |
| **04** | `Ejercicio4` | Calculadora básica (`+`, `-`, `*`, `/`) con `switch` y validación de división por cero. | Medio |
| **05** | `Ejercicio5` | Verifica si un año ingresado es bisiesto según reglas de divisibilidad. | Medio |
| **06** | `Ejercicio6` | Clasificación de notas entre 0 y 100 con validación de rango. | Medio |
| **07** | `Ejercicio7` | Compara tres números, determina el mayor e identifica posibles empates. | Medio |
| **08** | `Ejercicio8` | Calcula descuentos escalonados (`10%`, `15%`, `20%`) según el monto de compra. | Medio |
| **09** | `Ejercicio9` | Simulación de inicio de sesión (`admin` / `1234`) validando cadenas con `.equals()`. | Básico |
| **10** | `Ejercicio10` | Cálculo y clasificación del Índice de Masa Corporal (IMC). | Avanzado |

---

### 🔹 Parte 2: Ciclos y Arreglos (`GA3-AA2-EV03`)
| # | Clase | Descripción | Nivel |
| :-: | :--- | :--- | :---: |
| **11** | `Ejercicio11` | Imprime los números del 1 al 50 usando un ciclo `for`. | Básico |
| **12** | `Ejercicio12` | Imprime los números en orden descendente del 50 al 1 usando `for`. | Básico |
| **13** | `Ejercicio13` | Muestra los números pares del 1 al 100 con ciclo `for`. | Básico |
| **14** | `Ejercicio14` | Muestra los números impares del 1 al 100 usando un ciclo `while`. | Básico |
| **15** | `Ejercicio15` | Calcula la sumatoria total de los números del 1 al 100 (`for`). | Básico |
| **16** | `Ejercicio16` | Calcula la sumatoria de los números impares del 1 al 50 (`for`). | Básico |
| **17** | `Ejercicio17` | Genera la tabla de multiplicar del número 7 (`for`). | Básico |
| **18** | `Ejercicio18` | Genera las tablas de multiplicar del 1 al 10 usando ciclos `for` anidados. | Medio |
| **19** | `Ejercicio19` | Cuenta cuántos múltiplos de 10 existen entre 1 y 200. | Medio |
| **20** | `Ejercicio20` | Lista los números del 1 al 100 divisibles entre 3 y 5 simultáneamente. | Medio |
| **21** | `Ejercicio21` | Calcula el factorial ($n!$) de un número ingresado usando `for`. | Medio |
| **22** | `Ejercicio22` | Declara un arreglo `int[]` de 10 elementos y los recorre con `for`. | Medio |
| **23** | `Ejercicio23` | Calcula la suma acumulada de todos los elementos de un arreglo. | Medio |
| **24** | `Ejercicio24` | Encuentra el valor máximo almacenado dentro de un arreglo. | Medio |
| **25** | `Ejercicio25` | Encuentra el valor mínimo almacenado dentro de un arreglo. | Medio |
| **26** | `Ejercicio26` | Cuenta cuántas veces aparece un número específico dentro de un arreglo. | Medio |
| **27** | `Ejercicio27` | Dibuja una matriz cuadrada de asteriscos (`*`) usando ciclos `for` anidados. | Avanzado |
| **28** | `Ejercicio28` | Muestra los primeros 20 números naturales junto con su potencia al cubo ($n^3$). | Medio |
| **29** | `Ejercicio29` | Recorre una cadena de texto (`String`) e imprime carácter por carácter. | Avanzado |

---

## ▶️ Cómo ejecutar el proyecto

1. Clona este repositorio en tu máquina local:
   ```bash
   git clone [https://github.com/YoiVA-1/Actividad-java.git](https://github.com/YoiVA-1/Actividad-java.git)

# 🗄️ ProgramandoAndoJava — Guía de Aprendizaje 2: Interfaces Gráficas, Excepciones y SQLite CRUD

Repositorio con el desarrollo práctico de la **Guía 2** del programa **Análisis y Desarrollo de Software** (Proyecto: *Construcción de Software con Persistencia Local*). En esta etapa evolucionamos de la consola hacia aplicaciones interactivas con **`JOptionPane`**, manejo controlado de excepciones (`try-catch`), Programación Orientada a Objetos (**POO**) y persistencia local mediante **SQLite JDBC**.

---

## 📋 Información Académica

* **Competencia:** Desarrollar aplicaciones de escritorio con interfaces interactivas y manejo de bases de datos relacionales.
* **Resultado de Aprendizaje:** Implementar CRUD (Create, Read, Update, Delete) utilizando SQLite y `JOptionPane` para la gestión de información.
* **Stack Tecnológico:** Java (JDK 8+), Java Swing (`javax.swing.JOptionPane`), SQLite JDBC Driver, Visual Studio Code.

---

## ⚙️ Configuración del Entorno y SQLite JDBC (`GA2-AA1-EV02`)

Para ejecutar los módulos con base de datos local en Visual Studio Code:

1. **Driver SQLite:** Descargar el archivo `.jar` oficial desde [Xerial SQLite JDBC Releases](https://github.com/xerial/sqlite-jdbc/releases) (ej. `sqlite-jdbc-3.49.x.jar`) y ubicarlo dentro de la carpeta `libs/` en la raíz del proyecto.
2. **Referencia en VS Code:** Asegurar que el archivo `.vscode/settings.json` contenga:
   ```json
   {
       "java.project.referencedLibraries": [
           "libs/**/*.jar"
       ]
   }
   ```
## 📂 Estructura de Actividades y Módulos

### 🔹 1. Migración a `JOptionPane` (`GA2-AA1-EV01`)
Sustitución de flujos de entrada/salida en consola (`Scanner` y `System.out`) por cuadros de diálogo gráficos (`JOptionPane.showInputDialog` y `JOptionPane.showMessageDialog`).

---

### 🔹 2. Manejo de Excepciones (`try-catch`)
Implementación de captura y lanzamiento manual de excepciones para evitar cierres inesperados del programa:

| # | Clase | Descripción | Excepciones Controladas | Nivel |
| :-: | :--- | :--- | :--- | :---: |
| **01** | `Ej1Division` | División entera con validación de formato numérico y división entre cero. | `NumberFormatException`, `ArithmeticException` | Básico |
| **02** | `Ej2Temperatura` | Conversión de Celsius a Fahrenheit validando entradas decimales (`Double`). | `NumberFormatException` | Básico |
| **03** | `Ej3IMC` | Cálculo de IMC con lanzamiento manual (`throw`) cuando la estatura es `0`. | `NumberFormatException`, `ArithmeticException` | Básico |
| **04** | `Ej4Arreglo` | Consulta de nombres por índice controlando límites del arreglo (`0` a `4`). | `NumberFormatException`, `ArrayIndexOutOfBoundsException` | Básico |
| **05** | `Ej5Bucle` | Validación iterativa (`while`) de rangos numéricos (`1` a `100`) con `throw`. | `NumberFormatException`, `IllegalArgumentException` | Intermedio |
| **06** | `Ej6Null` | Control de cancelación o cierre de ventana (`null`) en `showInputDialog`. | `NullPointerException` | Intermedio |

---

### 🔹 3. Arquitectura de Persistencia (`ConexionDb`)
* **`ConexionDB.java`:** Centraliza el enlace JDBC mediante la cadena `jdbc:sqlite:mibasededatos.db`.
* **`InicializarDB.java`:** Ejecuta sentencias DDL (`CREATE TABLE IF NOT EXISTS`) para estructurar automáticamente la base de datos local `.db` al iniciar.

---

### 🔹 4. Sistema Seguro con Autenticación y CRUD (`GA2-AA2-EV03` / `GA2-AA2-EV04`)
Aplicación modular desarrollada bajo el paradigma **POO** con consultas parametrizadas (`PreparedStatement`) para prevenir inyección SQL:

* **Modelos POO:** Clases encapsuladas con atributos privados, constructores, *getters* y *setters* (`Usuario` y entidad de negocio).
* **Módulo de Autenticación (Login):** Validación de credenciales contra la tabla `usuarios` mediante `JOptionPane` con límite de **3 intentos** y opción de **Cerrar Sesión**.
* **Operaciones CRUD Completas:**
  * **Create (`agregar`):** Inserción de nuevos registros con `PreparedStatement`.
  * **Read (`verTodos`):** Consulta y listado formateado de registros en ventana emergente.
  * **Update (`actualizar`):** Modificación de registros existentes filtrados por `ID`.
  * **Delete (`eliminar`):** Eliminación controlada por `ID` con cuadro de confirmación previa.

  ### 📊 Diagrama de Clases (UML)

![Diagrama de Clases Catálogo de Videojuegos](img/diagrama-imagen.png)

---

## ▶️ Ejecución

1. Clona el repositorio y ábrelo en **Visual Studio Code**.
2. Verifica que el `.jar` de SQLite esté en `libs/`.
3. Ejecuta `Main.java` (`F5`) para inicializar la base de datos `.db` y desplegar el menú interactivo.