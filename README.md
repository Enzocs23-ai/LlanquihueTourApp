![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Actividad Sumativa 2 (Semana 5) – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Enzo Caramori Salazar
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Virtual - Sede Online

---

## 📘 Descripción general del sistema
Este proyecto corresponde a la **Actividad Sumativa de la Semana 5 (Experiencia 2: Organización modular y creación de una librería personalizada)** de la asignatura *Desarrollo Orientado a Objetos. Se trata de un sistema orientado a objetos desarrollado en Java para la agencia **Llanquihue Tour**, diseñado para leer registros desde un archivo externo (`.txt`), instanciar entidades compuestas (`Tour` y `Guia`), gestionar colecciones dinámicas (`ArrayList`, `HashMap` y `Stack`) y encapsular una estructura de datos propia reutilizable (`CatalogoPersonalizado<T>`).

La solución implementa principios de abstracción, encapsulamiento estricto, composición entre clases (`has-a`), manejo controlado de excepciones (`IOException` y `NumberFormatException`), organización modular por paquetes funcionales y empaquetamiento ejecutable (`.jar`) para su distribución.

---

### 🧱 Estructura general del proyecto
```text
📁 LlanquihueTourApp/
├── out/
│   └── artifacts/
│       └── LlanquihueTourApp_jar/
│           └── LlanquihueTourApp.jar   # Versión ejecutable distribuible (.jar)
├── src/
│   ├── data/
│   │   └── GestorDatos.java            # Lectura de .txt, indexación en HashMap y filtrado de datos
│   ├── model/
│   │   ├── Guia.java                   # Entidad componente (nombre y RUT del guía)
│   │   └── Tour.java                   # Entidad principal encapsulada con composición (has-a Guia)
│   ├── resources/
│   │   └── tours.txt                   # Fuente de datos con registros separados por punto y coma (;)
│   ├── ui/
│   │   └── Main.java                   # Clase principal con pruebas de colecciones, pila LIFO y despliegue
│   └── util/
│       └── CatalogoPersonalizado.java  # Librería / estructura de datos propia genérica <T> (List + Stack)
└── README.md                           # Documentación técnica del proyecto

```

---

### ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub abriendo tu terminal y ejecutando:
   git clone https://github.com/Enzocs23-ai/LlanquihueTourApp.git
2. Abre el proyecto en IntelliJ IDEA. 
3. Verifica que el SDK del proyecto esté configurado con Java 17 o superior y que la ruta src/resources/tours.txt coincida con la variable rutaArchivo en Main.java. 
4. Ejecución desde el IDE: Localiza el archivo Main.java dentro del paquete ui y selecciona Run 'Main.main()'. 
5. Ejecución desde el archivo distribuible (.jar): Desde la carpeta raíz del proyecto, ejecuta en terminal: java -jar out/artifacts/LlanquihueTourApp_jar/LlanquihueTourApp.jar
6. Revisa la salida generada por consola con el listado completo de tours, el catálogo filtrado por categoría (Gastronómico), la búsqueda rápida mediante diccionario (HashMap) y la operación de deshacer inserción mediante pila (Stack.pop).

---

**Repositorio GitHub:** https://github.com/Enzocs23-ai/LlanquihueTourApp.git  
**Fecha de entrega:** [23/11/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Sumativa Semana 5