package model;

// Interfaz que define el contrato de comportamiento común para todas las
// entidades operativas gestionables dentro de Llanquihue Tour.

public interface Registrable {

    // Genera un resumen legible con los datos propios de la entidad.
    // @return Cadena de texto con el resumen de la entidad.

    String mostrarResumen();
}
