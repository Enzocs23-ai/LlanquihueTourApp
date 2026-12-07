![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png) 
# 🧠 Actividad Formativa (Semana 7) – Desarrollo Orientado a Objetos I 

## 👤 Autor del proyecto 
- **Nombre completo:** Enzo Caramori Salazar 
- **Carrera:** Analista Programador Computacional 
- **Sede:** Campus Virtual - Sede Online

---
## 📘 Descripción general del sistema 
Este proyecto corresponde a la **Actividad Formativa de la Semana 7 (Experiencia 3: Aplicando polimorfismo y colecciones genéricas)** de la asignatura *Desarrollo Orientado a Objetos I*. Como continuación del sistema desarrollado para la agencia **Llanquihue Tour**, esta versión evoluciona la jerarquía de servicios turísticos para almacenarlos en una colección polimórfica y recorrerlos dinámicamente. 

La solución aplica: 
- **Sobrescritura de métodos (`@Override`):** Implementación y redefinición del método `mostrarInformacion()` en la superclase `ServicioTuristico` y sus subclases (`RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`).
- **Colecciones genéricas polimórficas:** Uso de `List<ServicioTuristico>` (`ArrayList`) en `GestorServicios` para agrupar al menos cinco instancias de distintas subclases.
- **Polimorfismo dinámico:** Recorrido mediante bucle `for-each` invocando `mostrarInformacion()` desde referencias del tipo base `ServicioTuristico`. 
- **Organización modular:** Separación clara de responsabilidades en los paquetes `model`, `data` y `ui`.

---

### 🧱 Estructura general del proyecto
```text
📁 LlanquihueTourApp/
├── src/
│   ├── data/
│   │   └── GestorServicios.java        # Carga y recorre una colección polimórfica List<ServicioTuristico>
│   ├── model/
│   │   ├── ServicioTurisitico.java     # Superclase base con el método mostrarInformacion()
│   │   ├── RutaGastronomica.java       # Subclase que sobrescribe mostrarInformacion() (numeroDeParadas)
│   │   ├── PaseoLacustre.java              # Subclase que sobrescribe mostrarInformacion() (tipoEmbarcacion)
│   │   └── ExcursionCultural.java          # Subclase que sobrescribe mostrarInformacion() (lugarHistorico)
│   └── ui/
│       └── Main.java                   # Clase principal que obtiene la lista y ejecuta el recorrido polimórfico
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
**Fecha de entrega:** [06/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Formativa Semana 7