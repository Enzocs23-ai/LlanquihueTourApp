package data;

import model.Guia;
import model.Tour;
import util.CatalogoPersonalizado;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase encargada de la persistencia, lectura de archivos externos y indexación
 * mediante diccionarios (HashMap) para búsquedas eficientes.
 *
 * @author Enzo Caramori Salazar
 * @version 2.0
 */
public class GestorDatos {

    // Diccionario (HashMap) para acceso rápido O(1) por nombre de tour
    private Map<String, Tour> indicePorNombre = new HashMap<>();

    /**
     * Lee el archivo .txt, instancia objetos compuestos (Tour + Guia) y los carga
     * tanto en la estructura propia CatalogoPersonalizado como en el HashMap.
     */
    public CatalogoPersonalizado<Tour> cargarDesdeArchivo(String rutaArchivo) {
        CatalogoPersonalizado<Tour> catalogo = new CatalogoPersonalizado<>("Catálogo Oficial Llanquihue Tour");
        indicePorNombre.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(";");

                if (partes.length == 5) {
                    try {
                        String nombreTour = partes[0].trim();
                        String tipo = partes[1].trim();
                        int precio = Integer.parseInt(partes[2].trim());
                        String nombreGuia = partes[3].trim();
                        String rutGuia = partes[4].trim();

                        // Composición: creación del objeto Guia y asignación al Tour
                        Guia guia = new Guia(nombreGuia, rutGuia);
                        Tour tour = new Tour(nombreTour, tipo, precio, guia);

                        // Inserción en librería propia y en diccionario HashMap
                        catalogo.agregar(tour);
                        indicePorNombre.put(nombreTour.toLowerCase(), tour);

                    } catch (NumberFormatException e) {
                        System.err.println("Advertencia en línea " + numeroLinea + ": precio inválido (" + partes[2] + ")");
                    }
                } else {
                    System.err.println("Advertencia en línea " + numeroLinea + ": formato de columnas incorrecto.");
                }
            }

            System.out.println("--> Éxito: Se cargaron " + catalogo.cantidad() + " tours desde el archivo.");

        } catch (IOException e) {
            System.err.println("Error crítico al leer el archivo: " + e.getMessage());
        }

        return catalogo;
    }

    /**
     * Búsqueda eficiente por clave única utilizando HashMap.
     */
    public Tour buscarPorNombreExacto(String nombre) {
        if (nombre == null) return null;
        return indicePorNombre.get(nombre.trim().toLowerCase());
    }

    /**
     * Filtra tours por categoría recorriendo la colección.
     */
    public List<Tour> filtrarPorTipo(CatalogoPersonalizado<Tour> catalogo, String tipo) {
        List<Tour> filtrados = new ArrayList<>();
        for (Tour t : catalogo.obtenerTodos()) {
            if (t.getTipo().equalsIgnoreCase(tipo)) {
                filtrados.add(t);
            }
        }
        return filtrados;
    }
}