package model;
// Subclase que representa un recorrido guiado de carácter cultural o patrimonial.
// Hereda de ServicioTuristico e incorpora el lugar histórico principal a visitar.

public class ExcursionCultural extends ServicioTuristico {

    // Atributo específico
    private  String lugarHistorico;

    // Constructor vacío
    public ExcursionCultural() {
        super();
    }

    // Constructor con parámetros que delega a la superclase con super(...)
    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    // Getter y Setter
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override public void mostrarInformacion() {
        System.out.println("[Excursión Cultural] " + getNombre()
                + " | Duración: " + getDuracionHoras() + " hrs"
                + " | Lugar histórico: " + lugarHistorico);
    }
}
