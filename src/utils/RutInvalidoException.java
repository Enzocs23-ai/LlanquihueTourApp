package utils;

// Excepción personalizada que se lanza cuando un RUT no cumple con el formato chileno válido
// (ej. 12345678-9 o 12345678-K).

public class RutInvalidoException extends Exception {

    // Constructor con mensaje descriptivo del error.
    // @param mensaje Detalle del motivo por el cual el RUT es inválido.

    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}