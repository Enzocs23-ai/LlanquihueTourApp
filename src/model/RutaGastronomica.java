package model;

// Subclase que representa una ruta gastronómica ofrecida por la agencia.

public class RutaGastronomica extends ServicioTuristico {

    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int precio, int numeroDeParadas) {
        super(nombre, duracionHoras, precio);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    @Override
    public String mostrarDatos() {
        return "[RUTA GASTRONÓMICA] " + super.toString()
                + " | Paradas culinarias: " + numeroDeParadas;
    }
}