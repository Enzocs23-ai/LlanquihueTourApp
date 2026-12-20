package model;

// Subclase que representa un paseo o navegación lacustre.

public class PaseoLacustre extends ServicioTuristico {

    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, int duracionHoras, int precio, String tipoEmbarcacion) {
        super(nombre, duracionHoras, precio);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String mostrarDatos() {
        return "[PASEO LACUSTRE] " + super.toString()
                + " | Embarcación: " + tipoEmbarcacion;
    }
}