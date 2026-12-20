package model;

// Representa un vehículo de transporte turístico de Llanquihue Tour.
// Implementa directamente la interfaz Registrable.

public class Vehiculo implements Registrable {

    private String id;
    private String modelo;
    private String patente;
    private int capacidadPasajeros;

    public Vehiculo(String id, String modelo, String patente, int capacidadPasajeros) {
        this.id = id;
        this.modelo = modelo;
        this.patente = patente;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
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
    public String registrar() {
        return "Vehículo " + modelo + " (Patente: " + patente + ") incorporado a la flota.";
    }

    @Override
    public String mostrarDatos() {
        return "[VEHÍCULO] ID: " + id
                + " | Modelo: " + modelo
                + " | Patente: " + patente
                + " | Capacidad: " + capacidadPasajeros + " pasajeros";
    }
}