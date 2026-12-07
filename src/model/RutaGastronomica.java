package model;

// Subclase que representa una ruta gastronómica.
// Hereda de ServicioTuristico e incorpora el número de paradas culinarias.

public class RutaGastronomica extends ServicioTuristico {
    // Atributo específico
    private int numeroDeParadas;

    // Constructor vacío
    public RutaGastronomica() {
        super();
    }

    // Constructor con parámetros que delega a la superclase con super(...)
    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    // Getter y Setter del atributo propio
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }
    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    // Sobrescritura combinando la información de la superclase y el atributo propio
    @Override public void mostrarInformacion() {
        System.out.println("[Ruta Gastronómica] " + getNombre()
                + " | Duración: " + getDuracionHoras()
                + " hrs" + " | Paradas culinarias: " + numeroDeParadas);
    }
}