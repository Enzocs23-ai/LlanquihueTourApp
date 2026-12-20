package model;

// Subclase que representa a un proveedor u operador externo aliado de Llanquihue Tour.
// Hereda de Persona e implementa el contrato de Registrable.

public class Proveedor extends Persona {

    private String razonSocial;
    private String rubro;

    // Constructor completo.

    public Proveedor(Rut rut, String nombre, String telefono, Direccion direccion,
                     String razonSocial, String rubro) {
        super(rut, nombre, telefono, direccion);
        this.razonSocial = razonSocial;
        this.rubro = rubro;
    }

    // Constructor sobrecargado con dirección por defecto.

    public Proveedor(Rut rut, String nombre, String telefono,
                     String razonSocial, String rubro) {
        super(rut, nombre, telefono);
        this.razonSocial = razonSocial;
        this.rubro = rubro;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = rubro;
    }

    @Override
    public String registrar() {
        return "Proveedor '" + razonSocial + "' (" + rubro + ") registrado con éxito.";
    }

    @Override
    public String mostrarDatos() {
        return "[PROVEEDOR] " + super.toString()
                + " | Razón Social: " + razonSocial
                + " | Rubro: " + rubro;
    }
}