package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

// Gestor encargado de almacenar y recorrer dinámicamente los distintos
// servicios turísticos mediante una colección polimórfica.

public class GestorServicios {
    private List<ServicioTuristico>  servicios =  new ArrayList<>();

    // Carga manualmente al menos cinco servicios combinando las distintas subclases.
// @return Lista polimórfica de tipo List<ServicioTuristico>.

    public List<ServicioTuristico> cargarServiciosDePrueba() {
    servicios.clear();

        // Instancias de RutaGastronomica
        servicios.add(new RutaGastronomica("Sabores del Lago Llanquihue", 4, 5));
        servicios.add(new RutaGastronomica("Tour de Cervezas y Cecinas", 3, 4));

        // Instancias de PaseoLacustre
        servicios.add(new PaseoLacustre("Navegación Bahía de Puerto Varas", 2, "Catamarán"));
        servicios.add(new PaseoLacustre("Travesía en Kayak Río Maullín", 3, "Kayak doble"));

        // Instancias de ExcursionCultural
        servicios.add(new ExcursionCultural("Circuito Patrimonial Frutillar", 5, "Teatro del Lago"));
        servicios.add(new ExcursionCultural("Historia de la Colonización Alemana", 4, "Museo Colonial Alemán"));

    return servicios;
    }

    // Recorre la colección aplicando polimorfismo dinámico desde la referencia ServicioTuristico.
    public void mostrarTodosLosServicios() {
        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }
    }
}