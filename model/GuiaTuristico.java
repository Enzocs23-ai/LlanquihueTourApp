package model;

// Subclase que representa a un guía turístico de Llanquihue Tour.

public class GuiaTuristico extends RecursoAgencia {

    private String especialidad;
    private int tarifaDiaria;

    public GuiaTuristico() {
        super();
    }

    public GuiaTuristico (String id, String nombre, String especialidad, int tarifaDiaria) {
        super(id, nombre);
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

    @Override
    public String mostrarResumen() {
        return "[GUÍA TURÍSTICO] ID: " + getId()
                + " | Nombre: " + getNombre()
                + " | Especialidad: " + especialidad
                + " | Tarifa diaria: $" + tarifaDiaria;
    }
}