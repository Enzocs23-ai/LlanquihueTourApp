package data;

import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

// Gestor central que administra las colecciones de Llanquihue Tour:
// - List<Registrable> para recorrido polimórfico e instanceof.
// - HashMap<String, Persona> para búsqueda rápida por RUT.
// - Stack<Registrable> para historial y operación de deshacer (LIFO).

public class GestorEntidades {

    private final List<Registrable> entidades;
    private final HashMap<String, Persona> mapaPersonasPorRut;
    private final Stack<Registrable> historialAltas;
    private final List<ServicioTuristico> catalogoServicios;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
        this.mapaPersonasPorRut = new HashMap<>();
        this.historialAltas = new Stack<>();
        this.catalogoServicios = new ArrayList<>();
    }

    // Carga los datos iniciales desde los archivos .txt en resources/.

    public void cargarDatosIniciales(String rutaPersonas, String rutaServicios) {
        for (Persona p : LectorArchivos.cargarPersonas(rutaPersonas)) {
            agregarEntidad(p);
        }
        for (ServicioTuristico s : LectorArchivos.cargarServicios(rutaServicios)) {
            catalogoServicios.add(s);
            agregarEntidad(s);
        }

        // Vehículo de flota inicial para demostrar todas las entidades
        agregarEntidad(new Vehiculo("V-01", "Mercedes-Benz Sprinter", "ABCD-12", 15));
    }

    // Agrega una entidad a la lista polimórfica, al Stack de historial y, si es Persona, al HashMap indexado por RUT.

    public void agregarEntidad(Registrable entidad) {
        if (entidad == null) {
            return;
        }
        entidades.add(entidad);
        historialAltas.push(entidad);

        if (entidad instanceof Persona) {
            Persona persona = (Persona) entidad;
            mapaPersonasPorRut.put(persona.getRut().getValor(), persona);
        }
    }

    // Busca una persona en O(1) usando el HashMap por RUT.

    public Persona buscarPersonaPorRut(String rutTexto) {
        if (rutTexto == null) {
            return null;
        }
        String clave = rutTexto.trim().replace(".", "").toUpperCase();
        return mapaPersonasPorRut.get(clave);
    }

    // Deshace el último registro agregado utilizando Stack (LIFO).

    public Registrable deshacerUltimoRegistro() {
        if (historialAltas.isEmpty()) {
            return null;
        }
        Registrable eliminado = historialAltas.pop();
        entidades.remove(eliminado);
        if (eliminado instanceof Persona) {
            Persona p = (Persona) eliminado;
            mapaPersonasPorRut.remove(p.getRut().getValor());
        }
        return eliminado;
    }

    // Filtra las entidades según la categoría seleccionada usando instanceof.

    public String filtrarPorTipo(String categoria) {
        StringBuilder sb = new StringBuilder();
        sb.append("RESULTADOS FILTRADOS POR: ").append(categoria.toUpperCase()).append("\n");
        sb.append("===================================================\n\n");

        int encontrados = 0;
        for (Registrable r : entidades) {
            boolean coincide = false;
            switch (categoria) {
                case "Clientes":
                    coincide = (r instanceof Cliente);
                    break;
                case "Guías":
                    coincide = (r instanceof GuiaTuristico);
                    break;
                case "Proveedores":
                    coincide = (r instanceof Proveedor);
                    break;
                case "Vehículos":
                    coincide = (r instanceof Vehiculo);
                    break;
                case "Servicios":
                    coincide = (r instanceof ServicioTuristico);
                    break;
                case "Reservas":
                    coincide = (r instanceof Reserva);
                    break;
            }
            if (coincide) {
                encontrados++;
                sb.append(encontrados).append(". ").append(r.mostrarDatos()).append("\n\n");
            }
        }

        if (encontrados == 0) {
            sb.append("No se encontraron registros en esta categoría.");
        } else {
            sb.append("Total encontrado: ").append(encontrados);
        }
        return sb.toString();
    }

    // Recorre la colección polimórfica aplicando instanceof para diferenciar cada tipo
    // en tiempo de ejecución y contabilizar totales.

    public String generarResumenGeneral() {
        if (entidades.isEmpty()) {
            return "No hay entidades registradas.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("RESUMEN GENERAL - LLANQUIHUE TOUR\n");
        sb.append("===================================================\n\n");

        int num = 1;
        int clientes = 0, guias = 0, proveedores = 0, vehiculos = 0, servicios = 0, reservas = 0;

        for (Registrable r : entidades) {
            sb.append(num++).append(". ").append(r.mostrarDatos()).append("\n");

            if (r instanceof Cliente) {
                clientes++;
                sb.append("   • Validación instanceof: Cliente (")
                        .append(((Cliente) r).getCategoria()).append(")\n");
            } else if (r instanceof GuiaTuristico) {
                guias++;
                sb.append("   • Validación instanceof: Guía habilitado en '")
                        .append(((GuiaTuristico) r).getEspecialidad()).append("'\n");
            } else if (r instanceof Proveedor) {
                proveedores++;
                sb.append("   • Validación instanceof: Proveedor rubro '")
                        .append(((Proveedor) r).getRubro()).append("'\n");
            } else if (r instanceof Vehiculo) {
                vehiculos++;
                sb.append("   • Validación instanceof: Vehículo patente ")
                        .append(((Vehiculo) r).getPatente()).append("\n");
            } else if (r instanceof ServicioTuristico) {
                servicios++;
                sb.append("   • Validación instanceof: Servicio turístico ($")
                        .append(((ServicioTuristico) r).getPrecio()).append(")\n");
            } else if (r instanceof Reserva) {
                reservas++;
                sb.append("   • Validación instanceof: Reserva activa por $")
                        .append(((Reserva) r).calcularTotal()).append("\n");
            }
            sb.append("\n");
        }

        sb.append("---------------------------------------------------\n");
        sb.append("TOTALES -> Clientes: ").append(clientes)
                .append(" | Guías: ").append(guias)
                .append(" | Proveedores: ").append(proveedores)
                .append(" | Vehículos: ").append(vehiculos)
                .append(" | Servicios: ").append(servicios)
                .append(" | Reservas: ").append(reservas)
                .append("\nTotal general en sistema: ").append(entidades.size());

        return sb.toString();
    }

    public List<ServicioTuristico> getCatalogoServicios() {
        return catalogoServicios;
    }
}