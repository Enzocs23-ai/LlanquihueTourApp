package data;

import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;

import java.util.ArrayList;

// Gestor encargado de almacenar, recorrer y diferenciar en tiempo de ejecución
// las entidades que implementan la interfaz Registrable.

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
        cargarDatosIniciales();
    }

    // Carga registros iniciales de prueba de las tres subclases.

    private void cargarDatosIniciales() {
        entidades.add(new GuiaTuristico("G-01", "Mateo Alvarado", "Kayak y Trekking", 45000));
        entidades.add(new Vehiculo("V-01", "Mercedes-Benz Sprinter", "ABCD-12", 15));
        entidades.add(new ColaboradorExterno("C-01", "Cervecería del Lago", "Gastronomía", "+56987654321"));
    }

    // Agrega una nueva entidad a la colección polimórfica.
    // @param entidad Objeto que implementa Registrable.

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    // Recorre la colección ArrayList<Registrable>, invoca mostrarResumen() de forma
    // polimórfica y aplica el operador instanceof para ejecutar lógica específica según el tipo real.
    // @return Texto formateado con el resumen y detalle diferenciado por tipo.

    public String generarResumenConValidacion() {
        if (entidades.isEmpty()) {
            return "No hay entidades registradas en el sistema.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("LISTADO DE ENTIDADES REGISTRADAS - LLANQUIHUE TOUR\n");
        sb.append("===================================================\n\n");

        int numero = 1;
        int contGuias = 0;
        int contVehiculos = 0;
        int contColaboradores = 0;

        for (Registrable entidad : entidades) {
            // 1. Llamada polimórfica numerada
            sb.append(numero++).append(". ").append(entidad.mostrarResumen()).append("\n");

            // 2. Detalle diferenciado con instanceof
            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                contGuias++;
                sb.append(" • Validación: Guía habilitado en '")
                        .append(guia.getEspecialidad()).append("'\n");
            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                contVehiculos++;
                sb.append(" • Validación: Transporte patente ")
                        .append(vehiculo.getPatente()).append(" operativo\n");
            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno colab = (ColaboradorExterno) entidad;
                contColaboradores++;
                sb.append(" • Validación: Aliado externo rubro '")
                        .append(colab.getRubro()).append("'\n");
            }
            sb.append("\n");
        }

        sb.append("---------------------------------------------------\n");
        sb.append("RESUMEN TOTAL:\n");
        sb.append(" • Guías turísticos: ").append(contGuias).append("\n");
        sb.append(" • Vehículos: ").append(contVehiculos).append("\n");
        sb.append(" • Colaboradores ext.: ").append(contColaboradores).append("\n");
        sb.append(" • Total general: ").append(entidades.size());

        return sb.toString();
    }
}