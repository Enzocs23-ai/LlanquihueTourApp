package model;

// Representa una dirección física dentro del ecosistema de Llanquihue Tour.
// Se integra mediante composición en las entidades de tipo Persona.

public class Direccion {

    private String calle;
    private String ciudad;
    private String region;

    // Constructor por defecto con valores iniciales seguros.

    public Direccion() {
        this.calle = "Sin Calle";
        this.ciudad = "Llanquihue";
        this.region = "Los Lagos";
    }

    // Constructor sobrecargado con calle y ciudad (asume región Los Lagos).
    // @param calle  Nombre de la calle y numeración.
    // @param ciudad Comuna o ciudad.

    public Direccion(String calle, String ciudad) {
        this(calle, ciudad, "Los Lagos");
    }

    // Constructor completo con todos los atributos.
    // @param calle  Nombre de la calle y numeración.
    // @param ciudad Comuna o ciudad.
    // @param region Región administrativa.

    public Direccion(String calle, String ciudad, String region) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.region = region;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return calle + ", " + ciudad + ", " + region;
    }
}