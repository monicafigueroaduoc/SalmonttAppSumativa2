package org.example.model;

/**
 * Representa a una persona que trabaja en un centro de cultivo.
 * <p>Contiene información personal, de contacto y
 *  * relaciones de composición con {@link Direccion} y {@link Contrato}.</p>
 */
public class Persona {
    private String nombre;
    private String apellido;
    private String rut;
    private String email;
    private String telefono;
    /**
     *  Composición.
     */
    private Direccion direccion;
    private Contrato contrato;

    /**
     * Constructor de {@code Persona} para
     * inicializar todos sus atributos.
     * <p>
     * @param nombre Nombre de la persona.
     * @param apellido Apellido de la persona.
     * @param rut RUT.
     * @param email Correo electrónico.
     * @param telefono Número de teléfono.
     * @param direccion Dirección objeto.
     * @param contrato Contrato objeto.
     */
    public Persona(String nombre, String apellido, String rut, String email, String telefono,  Direccion direccion, Contrato contrato) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
        this.contrato = contrato;
    }

        // Métodos de acceso getters y setters.
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getRut() {
        return rut;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public Contrato getContrato() {
        return contrato;
    }

    /**
     * Muestra la información completa de la persona, su dirección y contrato en forma legible.
     * @return texto con los datos personales de la persona, dirección y contrato.
     */
    @Override
    public String toString() {
        return "Nombre= " + nombre + "\n" +
                "Apellido= " + apellido + "\n" +
                "Rut= " + rut + "\n" +
                "Email= " + email + "\n" +
                "Telefono= " + telefono + "\n\n" +
                "===Direccion===\n" + direccion + "\n\n" +
                "===Contrato=== " + contrato + "\n";
    }
}
