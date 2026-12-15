package model;

// Subclase que representa a un proveedor o colaborador externo (ej. restaurante, operador).

public class ColaboradorExterno extends RecursoAgencia {

    private String rubro;
    private String telefono;

    public ColaboradorExterno() {
        super();
    }

    public ColaboradorExterno(String id, String nombre, String rubro, String telefono) {
        super(id, nombre);
        this.rubro = rubro;
        this.telefono = telefono;
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = rubro;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String mostrarResumen() {
        return "[COLABORADOR EXTERNO] ID: " + getId()
                + " | Empresa/Nombre: " + getNombre()
                + " | Rubro: " + rubro
                + " | Teléfono: " + telefono;
    }
}
