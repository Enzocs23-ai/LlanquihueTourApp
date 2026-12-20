package model;

// Superclase abstracta que representa un servicio turístico ofrecido por Llanquihue Tour.
// Implementa Registrable para integrarse en colecciones polimórficas.

public abstract class ServicioTuristico implements Registrable {

    private String nombre;
    private int duracionHoras;
    private int precio;

    public ServicioTuristico(String nombre, int duracionHoras, int precio) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
        this.precio = precio;
    }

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

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    @Override
    public String registrar() {
        return "Servicio '" + nombre + "' agregado al catálogo turístico.";
    }

    @Override
    public String toString() {
        return nombre + " (" + duracionHoras + " hrs | $" + precio + ")";
    }
}