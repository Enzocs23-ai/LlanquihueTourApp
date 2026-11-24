package util;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Estructura de datos propia y genérica que actúa como librería reutilizable.
 * Encapsula una lista dinámica de elementos y una pila (Stack) para historial
 * de operaciones, permitiendo deshacer la última inserción (LIFO).
 *
 * @param <T> Tipo de objeto gestionado por el catálogo.
 * @author Enzo Caramori Salazar
 * @version 1.0
 */
public class CatalogoPersonalizado<T> {
    private String nombreCatalogo;
    private List<T> elementos;       // Colección principal encapsulada
    private Stack<T> historialAltas; // Pila LIFO para historial y función "deshacer"

    public CatalogoPersonalizado(String nombreCatalogo) {
        this.nombreCatalogo = nombreCatalogo;
        this.elementos = new ArrayList<>();
        this.historialAltas = new Stack<>();
    }

    /**
     * Inserta un elemento en el catálogo y lo registra en la pila de historial.
     */
    public void agregar(T elemento) {
        if (elemento != null) {
            elementos.add(elemento);
            historialAltas.push(elemento);
        }
    }

    /**
     * Deshace la última inserción utilizando lógica LIFO (Stack.pop).
     *
     * @return El elemento eliminado, o null si el historial está vacío.
     */
    public T deshacerUltimaInsercion() {
        if (!historialAltas.isEmpty()) {
            T ultimo = historialAltas.pop();
            elementos.remove(ultimo);
            return ultimo;
        }
        return null;
    }

    /**
     * Accede a un elemento por su posición controlada.
     */
    public T obtener(int indice) {
        if (indice >= 0 && indice < elementos.size()) {
            return elementos.get(indice);
        }
        return null;
    }

    /**
     * Elimina un elemento específico del catálogo.
     */
    public boolean eliminar(T elemento) {
        historialAltas.remove(elemento);
        return elementos.remove(elemento);
    }

    /**
     * Retorna una copia segura de todos los elementos para recorrido sin comprometer el encapsulamiento.
     */
    public List<T> obtenerTodos() {
        return new ArrayList<>(elementos);
    }

    public int cantidad() {
        return elementos.size();
    }

    public String getNombreCatalogo() {
        return nombreCatalogo;
    }
}
