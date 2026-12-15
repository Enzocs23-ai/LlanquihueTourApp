package model;

// Superclase base que representa cualquier recurso operativo vinculado a la agencia
// (guías, vehículos o colaboradores externos).

public abstract class RecursoAgencia implements Registrable {
    private String id;
    private String nombre;

    public RecursoAgencia() {
    }
    public RecursoAgencia(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
