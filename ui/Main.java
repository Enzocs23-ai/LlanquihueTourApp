package ui;

import data.GestorDatos;
import model.Guia;
import model.Tour;
import util.CatalogoPersonalizado;

import java.util.List;

/**
 * Clase principal que demuestra el funcionamiento integral del sistema:
 * lectura de archivos, colecciones (List, HashMap, Stack) y librería propia.
 *
 * @author Enzo Caramori Salazar
 * @version 2.0
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=====================================================================================");
        System.out.println("              LLANQUIHUE TOUR - GESTIÓN MODULAR Y LIBRERÍA PERSONALIZADA             ");
        System.out.println("=====================================================================================\n");

        GestorDatos gestor = new GestorDatos();
        String rutaArchivo = "src/resources/tours.txt";

        // 1. Carga de datos hacia nuestra estructura personalizada CatalogoPersonalizado<Tour>
        CatalogoPersonalizado<Tour> catalogo = gestor.cargarDesdeArchivo(rutaArchivo);

        // 2. Recorrido completo de la colección
        System.out.println("\n--- 1. LISTADO COMPLETO (" + catalogo.getNombreCatalogo() + ") ---");
        for (Tour t : catalogo.obtenerTodos()) {
            System.out.println(t);
        }

        // 3. Filtrado por categoría (recorrido condicional en List)
        String filtroTipo = "Gastronómico";
        System.out.println("\n--- 2. FILTRADO POR TIPO: '" + filtroTipo.toUpperCase() + "' ---");
        List<Tour> gastronomicos = gestor.filtrarPorTipo(catalogo, filtroTipo);
        for (Tour t : gastronomicos) {
            System.out.println(t);
        }

        // 4. Búsqueda eficiente por clave única usando HashMap
        String nombreBuscado = "Ascenso Volcán Osorno";
        System.out.println("\n--- 3. BÚSQUEDA RÁPIDA EN DICCIONARIO (HashMap) ---");
        Tour encontrado = gestor.buscarPorNombreExacto(nombreBuscado);
        if (encontrado != null) {
            System.out.println("Resultado encontrado: " + encontrado);
        } else {
            System.out.println("No se encontró el tour: " + nombreBuscado);
        }

        // 5. Demostración de inserción y Stack LIFO (Deshacer última alta en librería propia)
        System.out.println("\n--- 4. OPERACIÓN DE INSERCIÓN Y PILA LIFO (Stack en Librería Propia) ---");
        Tour tourTemporal = new Tour("Kayak Río Maullín", "Aventura", 40000, new Guia("Laura Díaz", "18222333-4"));
        catalogo.agregar(tourTemporal);
        System.out.println("Tour agregado temporalmente -> Total en catálogo: " + catalogo.cantidad());

        Tour deshecho = catalogo.deshacerUltimaInsercion();
        System.out.println("Acción deshecha (Stack.pop) -> Se eliminó: " + deshecho.getNombre());
        System.out.println("Total final en catálogo tras deshacer: " + catalogo.cantidad());

        System.out.println("\n=====================================================================================");
        System.out.println("Ejecución finalizada correctamente.");
    }
}