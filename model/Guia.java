package model;

/**
 * Representa al guía turístico responsable de dirigir un tour.
 * Se integra mediante composición (has-a) dentro de la clase Tour.
 *
 * @author Enzo Caramori Salazar
 * @version 1.0
 */
public class Guia {
    private String nombre;
    private String rut;

    public Guia() {
        this.nombre = "Por asignar";
        this.rut = "00000000-0";
    }

    public Guia(String nombre, String rut) {
        this.nombre = nombre;
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    @Override
    public String toString() {
        return nombre + " (RUT: " + rut + ")";
    }
}