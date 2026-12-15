package ui;

import data.GestorEntidades;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.Dimension;
import java.awt.Font;

// Clase principal con interfaz gráfica basada en JOptionPane para gestionar
// guías turísticos, vehículos y colaboradores externos de Llanquihue Tour.

public class Main {
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();

        String[] opciones = {
                "Registrar Guía",
                "Registrar Vehículo",
                "Registrar Colaborador",
                "Ver Resumen (instanceof)",
                "Salir"
        };

        boolean continuar = true;

        while (continuar) {
            int seleccion = JOptionPane.showOptionDialog(
                    null, "Seleccione una operación para gestionar entidades de Llanquihue Tour:",
                    "Llanquihue Tour - Gestión de Entidades (Semana 8)",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones
            );

            switch (seleccion) {
                case 0: // Registrar Guía Turístico
                    registrarGuia(gestor);
                    break;

                    case 1: // Registrar Vehículo
                        registrarVehiculo(gestor);
                        break;

                        case 2: // Registrar Colaborador Externo
                            registrarColaborador(gestor);
                            break;

                            case 3: // Ver Resumen aplicando polimorfismo + instanceof
                                String reporte = gestor.generarResumenConValidacion();
                                System.out.println(reporte); // Respaldo en consola

                                JTextArea areaTexto = new JTextArea(reporte);
                                areaTexto.setEditable(false);
                                areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 12));

                                JScrollPane scroll = new JScrollPane(areaTexto);
                                scroll.setPreferredSize(new Dimension(650, 350));

                                JOptionPane.showMessageDialog(
                                        null,
                                        scroll,
                                        "Resumen de Entidades Registradas",
                                        JOptionPane.INFORMATION_MESSAGE
                                );
                                break;

                                case 4: // Salir
                                    case JOptionPane.CLOSED_OPTION: continuar = false;
                                    JOptionPane.showMessageDialog(null, "Sistema finalizado correctamente.");
                                    break;
            }
        }
    }

    private static void registrarGuia(GestorEntidades gestor) {
        String id = JOptionPane.showInputDialog(null, "Ingrese ID del Guía (ej. G-02):", "Nuevo Guía", JOptionPane.QUESTION_MESSAGE);
        if (id == null || id.trim().isEmpty()) return;

        String nombre = JOptionPane.showInputDialog(null, "Ingrese nombre completo del Guía:", "Nuevo Guía", JOptionPane.QUESTION_MESSAGE);
        if (nombre == null || nombre.trim().isEmpty()) return;

        String especialidad = JOptionPane.showInputDialog(null, "Ingrese especialidad (ej. Rutas Gastronómicas):", "Nuevo Guía", JOptionPane.QUESTION_MESSAGE);
        if (especialidad == null || especialidad.trim().isEmpty()) return;

        String tarifaTexto = JOptionPane.showInputDialog(null, "Ingrese tarifa diaria en pesos (ej. 50000):", "Nuevo Guía", JOptionPane.QUESTION_MESSAGE);
        if (tarifaTexto == null) return;

        try {
            int tarifa = Integer.parseInt(tarifaTexto.trim());
            gestor.agregarEntidad(new GuiaTuristico(id.trim(), nombre.trim(), especialidad.trim(), tarifa));
            JOptionPane.showMessageDialog(null, "Guía turístico registrado con éxito.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: La tarifa debe ser un número entero válido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void registrarVehiculo(GestorEntidades gestor) {
        String id = JOptionPane.showInputDialog(null, "Ingrese ID del Vehículo (ej. V-02):", "Nuevo Vehículo", JOptionPane.QUESTION_MESSAGE);
        if (id == null || id.trim().isEmpty()) return;

        String modelo = JOptionPane.showInputDialog(null, "Ingrese marca/modelo del Vehículo:", "Nuevo Vehículo", JOptionPane.QUESTION_MESSAGE);
        if (modelo == null || modelo.trim().isEmpty()) return;

        String patente = JOptionPane.showInputDialog(null, "Ingrese patente (ej. WXYZ-90):", "Nuevo Vehículo", JOptionPane.QUESTION_MESSAGE);
        if (patente == null || patente.trim().isEmpty()) return;

        String capTexto = JOptionPane.showInputDialog(null, "Ingrese capacidad de pasajeros (ej. 12):", "Nuevo Vehículo", JOptionPane.QUESTION_MESSAGE);
        if (capTexto == null) return;

        try {
            int capacidad = Integer.parseInt(capTexto.trim());
            gestor.agregarEntidad(new Vehiculo(id.trim(), modelo.trim(), patente.trim().toUpperCase(), capacidad));
            JOptionPane.showMessageDialog(null, "Vehículo registrado con éxito.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: La capacidad debe ser un número entero válido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void registrarColaborador(GestorEntidades gestor) {
        String id = JOptionPane.showInputDialog(null, "Ingrese ID del Colaborador (ej. C-02):", "Nuevo Colaborador", JOptionPane.QUESTION_MESSAGE);
        if (id == null || id.trim().isEmpty()) return;

        String nombre = JOptionPane.showInputDialog(null, "Ingrese nombre o razón social:", "Nuevo Colaborador", JOptionPane.QUESTION_MESSAGE);
        if (nombre == null || nombre.trim().isEmpty()) return;

        String rubro = JOptionPane.showInputDialog(null, "Ingrese rubro (ej. Alojamiento, Restaurante):", "Nuevo Colaborador", JOptionPane.QUESTION_MESSAGE);
        if (rubro == null || rubro.trim().isEmpty()) return;

        String telefono = JOptionPane.showInputDialog(null, "Ingrese teléfono de contacto:", "Nuevo Colaborador", JOptionPane.QUESTION_MESSAGE);
        if (telefono == null || telefono.trim().isEmpty()) return;

        gestor.agregarEntidad(new ColaboradorExterno(id.trim(), nombre.trim(), rubro.trim(), telefono.trim()));
        JOptionPane.showMessageDialog(null, "Colaborador externo registrado con éxito.");
    }
}