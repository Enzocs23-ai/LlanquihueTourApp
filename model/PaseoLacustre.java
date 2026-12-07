package model;

// Subclase que representa una actividad de navegación en lagos o ríos.
// Hereda de ServicioTuristico e incorpora el tipo de embarcación utilizada.

public class PaseoLacustre extends ServicioTuristico {

    // Atributo específico
    private String tipoEmbarcacion;

    // Constructor vacío
    public PaseoLacustre() {
        super();
    }

    // Constructor con parámetros que delega a la superclase con super(...)
    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    // Getter y Setter del atributo propio
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override public void mostrarInformacion() {
        System.out.println("[Paseo Lacustre] " + getNombre()
                + " | Duración: " + getDuracionHoras() + " hrs"
                + " | Embarcación: " + tipoEmbarcacion);
    }
}