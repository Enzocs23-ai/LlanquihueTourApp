package model;

// Superclase que representa un servicio turístico genérico ofrecido por Llanquihue Tour.
// Define los atributos y comportamientos comunes para todas las actividades turísticas.

public class ServicioTuristico {

    // Atributos encapsulados compartidos por toda la jerarquía private
    String nombre;
    private int duracionHoras;

    // Constructor vacío
    public ServicioTuristico() {
    }

    // Constructor con parámetros comunes
    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    // Métodos Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    // Muestra la información base del servicio turístico.
    // Este método será sobrescrito por las subclases para aplicar polimorfismo.
    public void mostrarInformacion() {
        System.out.println("Servicio: " + nombre + " | Duración: " + duracionHoras + " hrs");
    }

    // Representación textual de los atributos base
    @Override
    public String toString() {
        return "Servicio: " + nombre + " | Duración: " + duracionHoras + " hrs";
    }
}