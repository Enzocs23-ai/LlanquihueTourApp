package data;

import model.*;
import utils.RutInvalidoException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Clase utilitaria encargada de leer archivos .txt externos y transformarlos en objetos del dominio de Llanquihue Tour.

public class LectorArchivos {

    // Lee el archivo de personas y retorna una lista de objetos Persona (Cliente, GuiaTuristico o Proveedor).
    // @param rutaArchivo Ruta al archivo personas.txt.
    // @return Lista de personas cargadas válidamente.

    public static List<Persona> cargarPersonas(String rutaArchivo) {
        List<Persona> personas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (partes.length < 8) {
                    continue;
                }

                String tipo = partes[0].trim().toUpperCase();
                String rutTexto = partes[1].trim();
                String nombre = partes[2].trim();
                String telefono = partes[3].trim();
                String calle = partes[4].trim();
                String ciudad = partes[5].trim();
                String extra1 = partes[6].trim();
                String extra2 = partes[7].trim();

                try {
                    Rut rut = new Rut(rutTexto);
                    Direccion direccion = new Direccion(calle, ciudad);

                    switch (tipo) {
                        case "CLIENTE":
                            personas.add(new Cliente(rut, nombre, telefono, direccion, extra1, extra2));
                            break;
                        case "GUIA":
                            int tarifa = Integer.parseInt(extra2);
                            personas.add(new GuiaTuristico(rut, nombre, telefono, direccion, extra1, tarifa));
                            break;
                        case "PROVEEDOR":
                            personas.add(new Proveedor(rut, nombre, telefono, direccion, extra1, extra2));
                            break;
                    }
                } catch (RutInvalidoException | NumberFormatException e) {
                    System.err.println("Registro omitido en personas.txt (" + linea + "): " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer " + rutaArchivo + ": " + e.getMessage());
        }

        return personas;
    }

    // Lee el archivo de servicios turísticos y retorna una lista polimórfica de ServicioTuristico.
    // @param rutaArchivo Ruta al archivo servicios.txt.
    // @return Lista de servicios turísticos cargados.

    public static List<ServicioTuristico> cargarServicios(String rutaArchivo) {
        List<ServicioTuristico> servicios = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (partes.length < 5) {
                    continue;
                }

                String tipo = partes[0].trim().toUpperCase();
                String nombre = partes[1].trim();
                String extra = partes[4].trim();

                try {
                    int duracion = Integer.parseInt(partes[2].trim());
                    int precio = Integer.parseInt(partes[3].trim());

                    switch (tipo) {
                        case "GASTRONOMICA":
                            int paradas = Integer.parseInt(extra);
                            servicios.add(new RutaGastronomica(nombre, duracion, precio, paradas));
                            break;
                        case "LACUSTRE":
                            servicios.add(new PaseoLacustre(nombre, duracion, precio, extra));
                            break;
                        case "CULTURAL":
                            servicios.add(new ExcursionCultural(nombre, duracion, precio, extra));
                            break;
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Servicio omitido en servicios.txt (" + linea + "): " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer " + rutaArchivo + ": " + e.getMessage());
        }

        return servicios;
    }
}