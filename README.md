![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Actividad Sumativa (Semana 8) – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto 
- **Nombre completo:** Enzo Caramori Salazar 
- **Carrera:** Analista Programador Computacional 
- **Sede:** Campus Virtual - Sede Online

---
## 📘 Descripción general del sistema 
Este proyecto corresponde a la **Actividad Sumativa de la Semana 8 (Experiencia 3: Integrando interfaces, polimorfismo y estructuras dinámicas)** de la asignatura *Desarrollo Orientado a Objetos I*. Como evolución del sistema desarrollado para la agencia de turismo **Llanquihue Tour** (`LlanquihueTourApp`), esta versión amplía la plataforma para gestionar entidades operativas clave como guías turísticos, vehículos y colaboradores externos. 

La solución integra los siguientes pilares de diseño orientado a objetos: 
- **Contrato común mediante interfaz (`Registrable`):** Define el método `mostrarResumen()`, implementado por tres entidades distintas para garantizar un comportamiento unificado. 
- **Herencia y jerarquía funcional:** Superclase abstracta `RecursoAgencia` y tres subclases especializadas (`GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`). 
- **Colecciones genéricas y validación con `instanceof`:** Uso de `ArrayList<Registrable>` en `GestorEntidades` para almacenar las entidades, recorrerlas de forma polimórfica y diferenciar su tipo real en tiempo de ejecución mediante `instanceof` y *downcasting* seguro.
- **Interfaz gráfica básica (GUI):** Menú interactivo implementado con `JOptionPane`, `JTextArea` y `JScrollPane` en `Main.java` que permite registrar nuevas entidades desde pantalla y visualizar el listado completo de forma ordenada.

---

### 🧱 Estructura general del proyecto
```text
📁 LlanquihueTourApp/
├── src/
│   ├── data/
│   │   ├── GestorEntidades.java # Administra ArrayList<Registrable>, valida tipos con instanceof y genera el resumen
│   │   └── GestorServicios.java # Gestor de servicios turísticos (semanas anteriores)
│   ├──model/ 
│   │ ├── Registrable.java # Interfaz común con el método abstracto mostrarResumen() 
│   │ ├── RecursoAgencia.java # Superclase abstracta base que implementa Registrable (id, nombre) 
│   │ ├── GuiaTuristico.java # Subclase de RecursoAgencia (especialidad, tarifaDiaria) 
│   │ ├── Vehiculo.java # Subclase de RecursoAgencia (patente, capacidadPasajeros) 
│   │ ├── ColaboradorExterno.java # Subclase de RecursoAgencia (rubro, telefono) 
│   │ ├── ServicioTuristico.java # Superclase de servicios turísticos (semanas anteriores) 
│   │ ├── RutaGastronomica.java # Subclase de ServicioTuristico 
│   │ ├── PaseoLacustre.java # Subclase de ServicioTuristico 
│   │ └── ExcursionCultural.java # Subclase de ServicioTuristico 
│   └── ui/
│       └── Main.java                   # Clase principal con interfaz gráfica (JOptionPane) para ingreso y visualización
└── README.md                           # Documentación técnica del proyecto
```

---

### ⚙️ Instrucciones para clonar y ejecutar el proyecto

### Desde IntelliJ IDEA

1. Clona el repositorio desde GitHub abriendo tu terminal y ejecutando:

```
git clone https://github.com/Enzocs23-ai/LlanquihueTourApp.git

```

1. Abre el proyecto en **IntelliJ IDEA**.
2. Verifica que el SDK del proyecto esté configurado con **Java 17 o superior**.
3. Localiza el archivo `Main.java` dentro del paquete `src/ui/` y selecciona **Run 'Main.main()'**.
4. Revisa en la consola la salida polimórfica generada por cada servicio turístico al invocar `mostrarInformacion()`.

### Desde terminal (compilación y ejecución manual)

1. Ubícate en la carpeta raíz del proyecto (`LlanquihueTourApp`) y compila los paquetes:

```
javac -d out src/model/*.java src/data/*.java src/ui/*.java

```

2. Ejecuta la clase principal:

```
java -cp out ui.Main
```

---

**Repositorio GitHub:** https://github.com/Enzocs23-ai/LlanquihueTourApp.git  
**Fecha de entrega:** [14/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Sumativa Semana 8