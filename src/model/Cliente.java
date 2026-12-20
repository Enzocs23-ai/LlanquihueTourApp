package model;

// Subclase que representa a un cliente de Llanquihue Tour.
// Hereda de Persona e implementa el contrato de Registrable.

public class Cliente extends Persona {

    private String correo;
    private String categoria; // Ej: "Frecuente", "Nuevo", "Corporativo"

    /**
     * Constructor completo.
     *
     * @param rut       RUT validado del cliente.
     * @param nombre    Nombre completo.
     * @param telefono  Teléfono de contacto.
     * @param direccion Dirección física (composición).
     * @param correo    Correo electrónico.
     * @param categoria Categoría del cliente.
     */
    public Cliente(Rut rut, String nombre, String telefono, Direccion direccion,
                   String correo, String categoria) {
        super(rut, nombre, telefono, direccion);
        this.correo = correo;
        this.categoria = categoria;
    }

    /**
     * Constructor sobrecargado que asigna categoría "Estándar" y dirección por defecto.
     */
    public Cliente(Rut rut, String nombre, String telefono, String correo) {
        super(rut, nombre, telefono);
        this.correo = correo;
        this.categoria = "Estándar";
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String registrar() {
        return "Cliente '" + getNombre() + "' (RUT: " + getRut() + ") registrado en categoría " + categoria + ".";
    }

    @Override
    public String mostrarDatos() {
        return "[CLIENTE] " + super.toString()
                + " | Correo: " + correo
                + " | Categoría: " + categoria;
    }
}