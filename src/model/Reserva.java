package model;

import java.util.ArrayList;
import java.util.List;

// Representa una reserva o paquete turístico contratado por un cliente.
// Aplica composición con Cliente y una colección de ServicioTuristico.

public class Reserva implements Registrable {

    private String codigoReserva;
    private Cliente cliente;
    private List<ServicioTuristico> servicios;

    public Reserva(String codigoReserva, Cliente cliente) {
        this.codigoReserva = codigoReserva;
        this.cliente = cliente;
        this.servicios = new ArrayList<>();
    }

    // Agrega un servicio turístico al itinerario de la reserva.

    public void agregarServicio(ServicioTuristico servicio) {
        if (servicio != null) {
            servicios.add(servicio);
        }
    }

    // Calcula el monto total sumando el precio de todos los servicios incluidos.

    public int calcularTotal() {
        int total = 0;
        for (ServicioTuristico s : servicios) {
            total += s.getPrecio();
        }
        return total;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ServicioTuristico> getServicios() {
        return servicios;
    }

    @Override
    public String registrar() {
        return "Reserva " + codigoReserva + " creada para el cliente " + cliente.getNombre() + ".";
    }

    @Override
    public String mostrarDatos() {
        StringBuilder sb = new StringBuilder();
        sb.append("[RESERVA ").append(codigoReserva).append("] ")
                .append("Cliente: ").append(cliente.getNombre())
                .append(" (").append(cliente.getRut()).append(")")
                .append(" | Servicios: ").append(servicios.size())
                .append(" | Total: $").append(calcularTotal());
        return sb.toString();
    }
}