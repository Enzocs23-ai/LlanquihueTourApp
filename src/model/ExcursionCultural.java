package model;

// Subclase que representa una excursión patrimonial o cultural.

public class ExcursionCultural extends ServicioTuristico {

    private String lugarHistorico;

    public ExcursionCultural(String nombre, int duracionHoras, int precio, String lugarHistorico) {
        super(nombre, duracionHoras, precio);
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public String mostrarDatos() {
        return "[EXCURSIÓN CULTURAL] " + super.toString()
                + " | Lugar histórico: " + lugarHistorico;
    }
}