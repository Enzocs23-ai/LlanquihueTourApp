![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluación Final Transversal (Semana 9) – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Enzo Caramori Salazar
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Virtual - Sede Online

---

## 📘 Descripción general del sistema
Este proyecto corresponde a la **Evaluación Final Transversal (Semana 9)** de la asignatura *Desarrollo Orientado a Objetos I*. Consiste en un prototipo modular desarrollado en Java para modernizar la gestión operativa y administrativa de la agencia de turismo **Llanquihue Tour** (`LlanquihueTourApp`).

La solución integra los principios fundamentales de la Programación Orientada a Objetos:
- **Encapsulamiento y validaciones:** Atributos privados con métodos de acceso, sobrecarga de constructores y validación de formato mediante la excepción personalizada `RutInvalidoException`.
- **Composición de clases:** Relación *has-a* entre `Persona`, `Rut` y `Direccion`, así como en `Reserva` al agrupar un `Cliente` y una lista de `ServicioTuristico`.
- **Herencia, interfaces y polimorfismo:** Contrato común definido en la interfaz `Registrable` (`registrar()` y `mostrarDatos()`), implementado por la jerarquía de `Persona` (`Cliente`, `GuiaTuristico`, `Proveedor`), la jerarquía de `ServicioTuristico` (`RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural`), `Vehiculo` y `Reserva`.
- **Colecciones dinámicas y lectura de archivos `.txt`:** Carga inicial desde `personas.txt` y `servicios.txt` hacia `List<Registrable>`, `HashMap<String, Persona>` (búsqueda rápida por RUT) y `Stack<Registrable>` (historial para deshacer registros), aplicando diferenciación en tiempo de ejecución mediante `instanceof`.
- **Interfaz gráfica (GUI):** Menú interactivo ordenado con `JOptionPane`, botones agrupados por categoría y paneles con desplazamiento (`JTextArea` + `JScrollPane`).

---

## 🧱 Estructura del proyecto y resumen de clases

```text
📁 LlanquihueTourApp/
├── resources/
│   ├── personas.txt                   # Datos de prueba: clientes, guías y proveedores
│   └── servicios.txt                  # Datos de prueba: rutas, paseos y excursiones
├── src/
│   ├── app/
│   │   └── Main.java                  # Punto de entrada con menú GUI (JOptionPane) agrupado por funciones
│   ├── data/
│   │   ├── LectorArchivos.java        # Lectura de archivos .txt externos y parseo a objetos de dominio
│   │   └── GestorEntidades.java       # Administra List<Registrable>, HashMap, Stack y validación instanceof
│   ├── model/
│   │   ├── Registrable.java           # Interfaz común con registrar() y mostrarDatos()
│   │   ├── Rut.java                   # Encapsula y valida el RUT chileno
│   │   ├── Direccion.java             # Dirección física con constructores sobrecargados
│   │   ├── Persona.java               # Superclase abstracta (compone Rut y Direccion)
│   │   ├── Cliente.java               # Subclase de Persona (correo, categoría)
│   │   ├── GuiaTuristico.java         # Subclase de Persona (especialidad, tarifaDiaria)
│   │   ├── Proveedor.java             # Subclase de Persona (razonSocial, rubro)
│   │   ├── Vehiculo.java              # Entidad de transporte que implementa Registrable
│   │   ├── ServicioTuristico.java     # Superclase abstracta de servicios turísticos
│   │   ├── RutaGastronomica.java      # Subclase de ServicioTuristico (numeroDeParadas)
│   │   ├── PaseoLacustre.java         # Subclase de ServicioTuristico (tipoEmbarcacion)
│   │   ├── ExcursionCultural.java     # Subclase de ServicioTuristico (lugarHistorico)
│   │   └── Reserva.java               # Composición de Cliente y servicios turísticos contratados
│   └── utils/
│       └── RutInvalidoException.java  # Excepción personalizada para validar el formato del RUT
└── README.md                          # Documentación técnica del proyecto
```

---

### ⚙️ Instrucciones para clonar y ejecutar el proyecto

### Desde IntelliJ IDEA

1. Clona el repositorio desde GitHub abriendo tu terminal y ejecutando:

```
git clone https://github.com/Enzocs23-ai/LlanquihueTourApp.git

```

1. Abre la carpeta raíz del proyecto en IntelliJ IDEA. 
2. Verifica que el Project SDK esté configurado con Java 17 o superior. 
3. Asegúrate de que la carpeta resources/ (con personas.txt y servicios.txt) esté ubicada en la raíz del proyecto. 
4. Localiza Main.java dentro del paquete src/app/ y selecciona Run 'Main.main()'. 
5. Interactúa con el menú gráfico para consultar el resumen general (instanceof), buscar por RUT, filtrar por categoría, registrar nuevas entidades, crear reservas o deshacer el último registro.

### Desde terminal (compilación y ejecución manual)

1. Ubícate en la carpeta raíz del proyecto (`LlanquihueTourApp`) y compila los paquetes:

```
javac -d out src/utils/*.java src/model/*.java src/data/*.java src/app/*.java
```

2. Ejecuta la clase principal:

```
java -cp out app.Main
```

---

**Repositorio GitHub:** https://github.com/Enzocs23-ai/LlanquihueTourApp.git  
**Fecha de entrega:** [20/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal (Semana 9)