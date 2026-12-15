package model;

// Subclase que representa un vehículo de transporte turístico de la agencia.

public class Vehiculo extends RecursoAgencia {

    private String patente;
    private int capacidadPasajeros;

    public Vehiculo() {
        super();
    }

    public Vehiculo(String id, String nombre, String patente, int capacidadPasajeros) {
        super(id, nombre);
        this.patente = patente;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] ID: " + getId()
                + " | Modelo: " + getNombre()
                + " | Patente: " + patente + " | Capacidad: "
                + capacidadPasajeros + " pasajeros";
    }
}
