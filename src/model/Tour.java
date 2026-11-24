package model;

/**
 * Entidad de dominio que representa un tour turístico de Llanquihue Tour.
 * Aplica encapsulamiento estricto y composición con la clase Guia.
 *
 * @author Enzo Caramori Salazar
 * @version 2.0
 */
public class Tour {
    private String nombre;
    private String tipo;
    private int precio;
    private Guia guia; // Relación de composición: Un Tour tiene un (has-a) Guia

    public Tour() {
        this.guia = new Guia();
    }

    public Tour(String nombre, String tipo, int precio, Guia guia) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.guia = (guia != null) ? guia : new Guia();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio del tour no puede ser negativo.");
        }
        this.precio = precio;
    }

    public Guia getGuia() {
        return guia;
    }

    public void setGuia(Guia guia) {
        this.guia = guia;
    }

    @Override
    public String toString() {
        return String.format("Tour: %-30s | Tipo: %-13s | Precio: $%-6d | Guía: %s",
                nombre, tipo, precio, guia.toString());
    }
}