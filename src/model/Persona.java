package model;

// Superclase abstracta que representa a una persona vinculada a Llanquihue Tour
// (Cliente, Guía Turístico o Proveedor). Aplica composición con Rut y Direccion.

public abstract class Persona implements Registrable {

    private Rut rut;
    private String nombre;
    private String telefono;
    private Direccion direccion;

    // Constructor completo.
    // @param rut       Objeto Rut previamente validado.
    // @param nombre    Nombre completo de la persona.
    // @param telefono  Teléfono de contacto.
    // @param direccion Objeto Direccion asociado por composición.

    public Persona(Rut rut, String nombre, String telefono, Direccion direccion) {
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = (direccion != null) ? direccion : new Direccion();
    }

    // Constructor sobrecargado que asigna una dirección por defecto.
    // @param rut      Objeto Rut previamente validado.
    // @param nombre   Nombre completo de la persona.
    // @param telefono Teléfono de contacto.

    public Persona(Rut rut, String nombre, String telefono) {
        this(rut, nombre, telefono, new Direccion());
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "RUT: " + (rut != null ? rut : "N/A")
                + " | Nombre: " + nombre
                + " | Teléfono: " + telefono
                + " | Dirección: " + (direccion != null ? direccion : "N/A");
    }
}