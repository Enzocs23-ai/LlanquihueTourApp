package ui;

import data.GestorServicios;
import model.ServicioTuristico;
import java.util.List;

// Clase principal del sistema LlanquihueTourApp
// Demuestra el uso de colecciones polimórficas y sobrescritura de métodos.

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================================================");
        System.out.println(" LLANQUIHUE TOUR - COLECCIÓN POLIMÓRFICA DE SERVICIOS (SEMANA 7) ");
        System.out.println("==========================================================================\\n");

        GestorServicios gestor = new GestorServicios();

        // 1. Cargar al menos 5 servicios de distintas subclases en List
        List<ServicioTuristico> listaServicios = gestor.cargarServiciosDePrueba();

        // 2. Recorrer la colección invocando mostrarInformacion() desde la referencia ServicioTuristico
        System.out.println("--- CATÁLOGO POLIMÓRFICO DE SERVICIOS ---");
        for (ServicioTuristico servicio : listaServicios) {
            servicio.mostrarInformacion();
        }

        System.out.println("\\nTotal de servicios cargados: " + listaServicios.size());
        System.out.println("==========================================================================");
        System.out.println("Ejecución finalizada correctamente.");
    }
}