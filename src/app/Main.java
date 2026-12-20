package app;

import data.GestorEntidades;
import model.*;
import utils.RutInvalidoException;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// Clase principal del prototipo Llanquihue Tour (EFT - Semana 9).
// Integra carga desde archivos .txt, colecciones (List, HashMap, Stack),
// polimorfismo e instanceof a través de una interfaz gráfica con JOptionPane.

public class Main {

    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        gestor.cargarDatosIniciales("resources/personas.txt", "resources/servicios.txt");

        boolean continuar = true;
        while (continuar) {
            int opcion = mostrarMenuPrincipal();

            switch (opcion) {
                case 0:
                    mostrarTextoLargo("Resumen General del Sistema", gestor.generarResumenGeneral());
                    break;
                case 1:
                    buscarPorRut(gestor);
                    break;
                case 2:
                    filtrarEntidades(gestor);
                    break;
                case 3:
                    menuRegistrarEntidad(gestor);
                    break;
                case 4:
                    crearReserva(gestor);
                    break;
                case 5:
                    Registrable deshecho = gestor.deshacerUltimoRegistro();
                    if (deshecho != null) {
                        JOptionPane.showMessageDialog(null, "Se deshizo el registro:\n" + deshecho.mostrarDatos());
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay registros en el historial para deshacer.");
                    }
                    break;
                default: // Presionó "Salir" o cerró la ventana con la X
                    continuar = false;
                    JOptionPane.showMessageDialog(null, "Sesión finalizada.");
                    break;
            }
        }
    }

    // Construye un menú vertical ordenado y agrupado por categorías dentro de JOptionPane.
    // @return Índice de la opción seleccionada, o -1 si se cierra o presiona Salir.

    private static int mostrarMenuPrincipal() {
        final int[] opcionElegida = {-1};

        JPanel contenedor = new JPanel();
        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
        contenedor.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JLabel encabezado = new JLabel("<html><b style='font-size:13px;'>Llanquihue Tour</b><br>"
                + "<span style='color:#555555;'>Seleccione una operación del sistema:</span></html>");
        encabezado.setAlignmentX(Component.LEFT_ALIGNMENT);
        contenedor.add(encabezado);
        contenedor.add(Box.createVerticalStrut(12));

        // Bloque 1: Consultas y Búsqueda
        JPanel panelConsultas = new JPanel(new GridLayout(0, 1, 6, 6));
        panelConsultas.setBorder(BorderFactory.createTitledBorder("Consultas y Búsqueda"));
        panelConsultas.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelConsultas.add(crearBotonMenu("Ver Resumen General", 0, opcionElegida));
        panelConsultas.add(crearBotonMenu("Buscar Persona por RUT", 1, opcionElegida));
        panelConsultas.add(crearBotonMenu("Filtrar Registros por Tipo", 2, opcionElegida));

        contenedor.add(panelConsultas);
        contenedor.add(Box.createVerticalStrut(10));

        // Bloque 2: Gestión y Acciones
        JPanel panelAcciones = new JPanel(new GridLayout(0, 1, 6, 6));
        panelAcciones.setBorder(BorderFactory.createTitledBorder("Gestión de Registros"));
        panelAcciones.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelAcciones.add(crearBotonMenu("Registrar Nueva Entidad", 3, opcionElegida));
        panelAcciones.add(crearBotonMenu("Crear Reserva Turística", 4, opcionElegida));
        panelAcciones.add(crearBotonMenu("Deshacer Último Registro", 5, opcionElegida));

        contenedor.add(panelAcciones);

        Object[] botonSalir = {"Salir"};
        JOptionPane.showOptionDialog(
                null,
                contenedor,
                "Sistema Integral Llanquihue Tour",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                botonSalir,
                botonSalir[0]
        );

        return opcionElegida[0];
    }

    // Crea un botón alineado a la izquierda que registra la opción elegida y cierra el diálogo.

    private static JButton crearBotonMenu(String texto, int indice, int[] opcionElegida) {
        JButton boton = new JButton(texto);
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setFocusPainted(false);
        boton.setPreferredSize(new Dimension(280, 32));
        boton.addActionListener(e -> {
            opcionElegida[0] = indice;
            Window ventana = SwingUtilities.getWindowAncestor(boton);
            if (ventana != null) {
                ventana.dispose();
            }
        });
        return boton;
    }

    // Permite registrar un Cliente, Guía Turístico, Proveedor o Vehículo desde la GUI.

    private static void menuRegistrarEntidad(GestorEntidades gestor) {
        String[] tipos = {"Cliente", "Guía Turístico", "Proveedor", "Vehículo"};
        int sel = JOptionPane.showOptionDialog(
                null, "¿Qué tipo de entidad desea registrar?", "Nuevo Registro",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]
        );
        if (sel == JOptionPane.CLOSED_OPTION) return;

        try {
            if (sel == 3) {
                String id = JOptionPane.showInputDialog("ID del vehículo (ej. V-02):");
                if (id == null) return;
                String modelo = JOptionPane.showInputDialog("Modelo:");
                if (modelo == null) return;
                String patente = JOptionPane.showInputDialog("Patente:");
                if (patente == null) return;
                int cap = Integer.parseInt(JOptionPane.showInputDialog("Capacidad de pasajeros:"));

                Vehiculo v = new Vehiculo(id.trim(), modelo.trim(), patente.trim().toUpperCase(), cap);
                gestor.agregarEntidad(v);
                JOptionPane.showMessageDialog(null, v.registrar());
                return;
            }

            String rutTxt = JOptionPane.showInputDialog("Ingrese RUT (ej. 12345678-9):");
            if (rutTxt == null) return;
            Rut rut = new Rut(rutTxt);

            String nombre = JOptionPane.showInputDialog("Nombre completo:");
            if (nombre == null) return;
            String telefono = JOptionPane.showInputDialog("Teléfono:");
            if (telefono == null) return;
            String calle = JOptionPane.showInputDialog("Calle y número:");
            if (calle == null) return;
            String ciudad = JOptionPane.showInputDialog("Ciudad:");
            if (ciudad == null) return;
            Direccion dir = new Direccion(calle.trim(), ciudad.trim());

            if (sel == 0) {
                String correo = JOptionPane.showInputDialog("Correo electrónico:");
                String cat = JOptionPane.showInputDialog("Categoría (Frecuente / Nuevo):");
                Cliente c = new Cliente(rut, nombre.trim(), telefono.trim(), dir, correo, cat);
                gestor.agregarEntidad(c);
                JOptionPane.showMessageDialog(null, c.registrar());
            } else if (sel == 1) {
                String esp = JOptionPane.showInputDialog("Especialidad:");
                int tarifa = Integer.parseInt(JOptionPane.showInputDialog("Tarifa diaria:"));
                GuiaTuristico g = new GuiaTuristico(rut, nombre.trim(), telefono.trim(), dir, esp, tarifa);
                gestor.agregarEntidad(g);
                JOptionPane.showMessageDialog(null, g.registrar());
            } else if (sel == 2) {
                String razon = JOptionPane.showInputDialog("Razón social:");
                String rubro = JOptionPane.showInputDialog("Rubro:");
                Proveedor p = new Proveedor(rut, nombre.trim(), telefono.trim(), dir, razon, rubro);
                gestor.agregarEntidad(p);
                JOptionPane.showMessageDialog(null, p.registrar());
            }
        } catch (RutInvalidoException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "RUT Inválido", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un número entero válido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (NullPointerException e) {
            // El usuario canceló uno de los cuadros de diálogo
        }
    }

    // Crea una reserva asociando un Cliente existente (buscado por RUT) y un ServicioTuristico.

    private static void crearReserva(GestorEntidades gestor) {
        String rutCliente = JOptionPane.showInputDialog("Ingrese RUT del cliente ya registrado (ej. 17557322-0):");
        if (rutCliente == null) return;

        Persona p = gestor.buscarPersonaPorRut(rutCliente);
        if (!(p instanceof Cliente)) {
            JOptionPane.showMessageDialog(null, "No se encontró un Cliente con ese RUT.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<ServicioTuristico> servicios = gestor.getCatalogoServicios();
        if (servicios.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay servicios disponibles.");
            return;
        }

        String codigo = JOptionPane.showInputDialog("Código de reserva (ej. RES-01):");
        if (codigo == null || codigo.trim().isEmpty()) return;

        Reserva reserva = new Reserva(codigo.trim().toUpperCase(), (Cliente) p);
        Object[] opcionesServicios = servicios.toArray();
        ServicioTuristico elegido = (ServicioTuristico) JOptionPane.showInputDialog(
                null, "Seleccione el servicio turístico:", "Agregar Servicio a Reserva",
                JOptionPane.QUESTION_MESSAGE, null, opcionesServicios, opcionesServicios[0]
        );

        if (elegido != null) {
            reserva.agregarServicio(elegido);
            gestor.agregarEntidad(reserva);
            JOptionPane.showMessageDialog(null, reserva.registrar() + "\n" + reserva.mostrarDatos());
        }
    }

    // Busca una persona en O(1) utilizando el HashMap de GestorEntidades.

    private static void buscarPorRut(GestorEntidades gestor) {
        String rut = JOptionPane.showInputDialog("Ingrese RUT a buscar (ej. 19985432-9):");
        if (rut == null) return;

        Persona encontrada = gestor.buscarPersonaPorRut(rut);
        if (encontrada != null) {
            JOptionPane.showMessageDialog(null, "Resultado encontrado:\n" + encontrada.mostrarDatos());
        } else {
            JOptionPane.showMessageDialog(null, "No existe ninguna persona registrada con el RUT: " + rut);
        }
    }

    // Filtra los registros del sistema según su tipo real usando instanceof.

    private static void filtrarEntidades(GestorEntidades gestor) {
        String[] categorias = {"Clientes", "Guías", "Proveedores", "Vehículos", "Servicios", "Reservas"};
        String elegida = (String) JOptionPane.showInputDialog(
                null, "Seleccione categoría a filtrar:", "Filtrar por Tipo",
                JOptionPane.QUESTION_MESSAGE, null, categorias, categorias[0]
        );
        if (elegida != null) {
            mostrarTextoLargo("Filtro: " + elegida, gestor.filtrarPorTipo(elegida));
        }
    }

    // Muestra textos largos en un JTextArea con barra de desplazamiento dentro de JOptionPane.

    private static void mostrarTextoLargo(String titulo, String contenido) {
        System.out.println(contenido);
        JTextArea area = new JTextArea(contenido);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(700, 380));
        JOptionPane.showMessageDialog(null, scroll, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}