# 📚 Sistema de Gestión de Estudiantes — Java

**Actividad Formativa 2 | Programación Orientada a Objetos**  
Ingeniería en Desarrollo de Software

---

## 📋 Descripción

Aplicación simple en Java que implementa los conceptos fundamentales de la **Programación Orientada a Objetos (POO)**:

- ✅ Declaración de clases y atributos
- ✅ Constructores parametrizados
- ✅ Instanciación de objetos
- ✅ Métodos getters y setters
- ✅ Métodos de comportamiento
- ✅ Encapsulamiento (`private`)

---

## 🗂️ Estructura del Proyecto

```
gestion-estudiantes/
└── src/
    ├── Estudiante.java          # Clase modelo con atributos y métodos
    ├── GestionEstudiantes.java  # Clase gestora con ArrayList
    └── Main.java                # Clase principal (punto de entrada)
```

---

## 🏗️ Clases

### `Estudiante`
Clase modelo que representa a un estudiante.

| Atributo   | Tipo     | Descripción               |
|------------|----------|---------------------------|
| `id`       | `int`    | Identificador único        |
| `nombre`   | `String` | Nombre del estudiante      |
| `apellido` | `String` | Apellido del estudiante    |
| `promedio` | `double` | Promedio académico         |
| `carrera`  | `String` | Carrera que cursa          |

**Métodos principales:** `mostrarInfo()`, `estaAprobado()`, getters y setters.

### `GestionEstudiantes`
Administra una colección de objetos `Estudiante` mediante un `ArrayList`.

**Métodos:** `agregarEstudiante()`, `mostrarTodos()`, `buscarPorId()`, `totalEstudiantes()`.

### `Main`
Clase principal que instancia los objetos y prueba todos los métodos.

---

## ▶️ Cómo ejecutar

### Requisitos
- Java JDK 17 o superior
- IntelliJ IDEA, Eclipse o NetBeans (recomendado)

### Desde consola

```bash
# Compilar
javac src/*.java -d out/

# Ejecutar
java -cp out/ Main
```

### Desde IntelliJ IDEA
1. Abrir el proyecto con **File > Open**
2. Verificar que el JDK esté configurado en **File > Project Structure**
3. Abrir `Main.java` y presionar el botón ▶️ **Run**

---

## 💻 Salida esperada

```
=== REGISTRO DE ESTUDIANTES ===
✔ Estudiante agregado: Ana García
✔ Estudiante agregado: Carlos López
✔ Estudiante agregado: María Martínez

=== LISTA COMPLETA DE ESTUDIANTES ===
================================
ID      : 1
Nombre  : Ana García
Carrera : Ingeniería en Software
Promedio: 8.50
Estado  : Aprobado
================================
...

Total de estudiantes registrados: 3
```

---

## 🛠️ Tecnologías

- **Lenguaje:** Java 17
- **IDE:** IntelliJ IDEA Community Edition
- **Control de versiones:** Git + GitHub

---

## 📖 Referencias

- Deitel, P., & Deitel, H. (2020). *Java: How to Program* (11th ed.). Pearson.
- Schildt, H. (2019). *Java: The Complete Reference* (11th ed.). McGraw-Hill.
- Oracle. (2023). *Java SE Documentation*. https://docs.oracle.com/en/java/
