# 🛒 Java Console App - Product Manager

Aplicación de consola en Java para gestionar productos (CRUD). Carga los datos desde un archivo JSON y permite crear, leer, actualizar y eliminar productos mediante un menú interactivo y sigue una estructura MVC (Modelo-Vista-Controlador).

---

## 🚀 Funcionalidades

- Crear productos con nombre y precio.
- Listar todos los productos.
- Buscar un producto por nombre.
- Actualizar el nombre y precio de un producto existente.
- Eliminar productos.
- Carga inicial de datos desde un archivo `products.json`.


---

## 📁 Estructura

- `model/`: Clase `Product`
- `service/`: Lógica del negocio (`ProductService`)
- `controller/`: Maneja el flujo de la app
- `view/`: Interacción con el usuario
- `resources/products.json`: Archivo con productos iniciales

---

## 📦 Dependencias necesarias

Este proyecto utiliza la librería [Jackson](https://github.com/FasterXML/jackson) para leer y escribir archivos JSON.

### 🔧 Instrucciones

1. Descargar estas librerías (JARs) y agregarlas al classpath del proyecto:

- [jackson-core](https://search.maven.org/artifact/com.fasterxml.jackson.core/jackson-core)
- [jackson-databind](https://search.maven.org/artifact/com.fasterxml.jackson.core/jackson-databind)
- [jackson-annotations](https://search.maven.org/artifact/com.fasterxml.jackson.core/jackson-annotations)

2. Asegurate de incluirlas en el proyecto desde tu IDE (IntelliJ, Eclipse, etc.)

## ▶️ Cómo ejecutar

1. Asegurate de tener Java 8+ instalado.
2. Colocá un archivo `products.json` en `resources/` con contenido como este:

```json
[
  { "id": 1, "name": "Producto A", "price": 10.0, "status": true },
  { "id": 2, "name": "Producto B", "price": 20.0, "status": true }
]
