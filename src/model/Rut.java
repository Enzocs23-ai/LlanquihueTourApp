package model;

import utils.RutInvalidoException;

// Representa y valida un Rol Único Tributario (RUT) chileno.
// Se integra mediante composición dentro de la clase Persona.

public class Rut {

    private String valor;

    // Constructor con validación inmediata del RUT.
    // @param valor Cadena con el RUT (con o sin puntos, con guión y dígito verificador).
    // @throws RutInvalidoException Si el RUT es nulo o no respeta el formato válido.

    public Rut(String valor) throws RutInvalidoException {
        setValor(valor);
    }

    public String getValor() {
        return valor;
    }

    // Normaliza (quita puntos y pasa a mayúsculas) y valida el RUT.
    // @param valor RUT a validar.
    // @throws RutInvalidoException Si no coincide con 7 u 8 dígitos, guión y dígito verificador.

    public void setValor(String valor) throws RutInvalidoException {
        if (valor == null) {
            throw new RutInvalidoException("El RUT no puede ser nulo.");
        }
        String limpio = valor.trim().replace(".", "").toUpperCase();
        if (!limpio.matches("^[0-9]{7,8}-[0-9K]$")) {
            throw new RutInvalidoException("RUT inválido ('" + valor + "'). Use el formato 12345678-9.");
        }
        this.valor = limpio;
    }

    @Override
    public String toString() {
        return valor;
    }
}