package model;

// Subclase que representa a un guía turístico de Llanquihue Tour.
// Hereda de Persona e implementa el contrato de Registrable.

public class GuiaTuristico extends Persona {
    private String especialidad;
    private int tarifaDiaria;

    // Constructor completo.

    public GuiaTuristico(Rut rut, String nombre, String telefono, Direccion direccion, String especialidad, int tarifaDiaria) {
        super(rut, nombre, telefono, direccion);
        this.especialidad = especialidad;
        this.tarifaDiaria = tarifaDiaria;
    }

    // Constructor sobrecargado con dirección por defecto.

    public GuiaTuristico(Rut rut, String nombre, String telefono, String especialidad, int tarifaDiaria) {
        super(rut, nombre, telefono);
        this.especialidad = especialidad;
        this.tarifaDiaria = tarifaDiaria;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getTarifaDiaria() {
        return tarifaDiaria;
    }

    public void setTarifaDiaria(int tarifaDiaria) {
        this.tarifaDiaria = tarifaDiaria;
    }

    @Override public String registrar() {
        return "Guía turístico '" + getNombre()
                + "' habilitado en especialidad: " + especialidad + ".";
    }

    @Override public String mostrarDatos() {
        return "[GUÍA TURÍSTICO] " + super.toString()
                + " | Especialidad: " + especialidad
                + " | Tarifa diaria: $" + tarifaDiaria;
    }
}