package org.example.model;

/**
 * La clase {@code Direccion} representa la ubicación física
 * asociada a una {@link Persona}.
 * <p>
 * Contiene información como calle, número, comuna, ciudad, región y código postal.
 * Es parte de una relación de composición {@code Persona tiene una Direccion.}
 */
public class Direccion {
    private String calle;
    private String numero;
    private String comuna;
    private String ciudad;
    private String region;
    private String codigoPostal;

    /**
     * Constructor para inicializar todos los
     * atributos de una dirección.
     * <p>
     * @param calle Nombre de la calle.
     * @param numero Número de la vivienda.
     * @param comuna Comuna.
     * @param ciudad Ciudad.
     * @param region Región.
     * @param codigoPostal Código Postal.
     */
    public Direccion(String calle, String numero, String comuna, String ciudad, String region, String codigoPostal) {
        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;
        this.ciudad = ciudad;
        this.region = region;
        this.codigoPostal = codigoPostal;
    }

    // Métodos de acceso getters y setters.
    public String getCalle() {
        return calle;
    }

    public String getNumero() {
        return numero;
    }

    public String getComuna() {
        return comuna;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getRegion() {
        return region;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    /**
     * Muestra la información completa de la dirección en forma legible.
     * @return texto con los datos de la dirección.
     */
    @Override
    public String toString() {
        return "Calle= " + calle + "\n" +
                "Numero= " + numero + "\n" +
                "Comuna= " + comuna + "\n" +
                "Ciudad= " + ciudad + "\n" +
                "Region= " + region + "\n" +
                "CodigoPostal= " + codigoPostal + "\n";
    }
}
