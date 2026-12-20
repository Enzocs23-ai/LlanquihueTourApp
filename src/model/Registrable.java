package model;

// Interfaz que define el contrato de comportamiento común para las entidades
// registrables dentro del sistema de Llanquihue Tour.

public interface Registrable {

    // Devuelve un mensaje de confirmación o resumen del registro de la entidad.
    // @return Cadena descriptiva del registro.

    String registrar();

    // Retorna los datos formateados de la entidad para su visualización.
    // @return Cadena con el detalle completo del objeto.

    String mostrarDatos();
}