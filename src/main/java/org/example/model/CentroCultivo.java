package org.example.model;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase {@code CentroCultivo} representa un Centro de cultivo de salmones
 * en el sistema {@code SalmonttAppSumativa2}.
 *
 * <p> Esta clase forma parte del paquete <b>model</b> y se
 * encarga de almacenar la información básica de cada centro
 * su nombre, comuna y las toneladas producidas en un año.</p>
 *
 * Almacena y manipula información leída desde un archivo txt.
 * Contiene una lista de trabajadores (composición).
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public class CentroCultivo {
    private String nombre;
    private String comuna;
    private double toneladasProducidas;
    private List<Persona> trabajadores = new ArrayList<>();

    /**
     * Constructor que inicializa todos los atributos
     * de los Centros de Cultivo.
     *
     * @param nombre Nombre del Centro de Cultivo.
     * @param comuna Comuna donde se encuentran los Centros.
     * @param toneladasProducidas Producción anual en toneladas.
     */
    public CentroCultivo(String nombre, String comuna, double toneladasProducidas) {
        this.nombre = nombre;
        this.comuna = comuna;
        this.toneladasProducidas = toneladasProducidas;
    }

    // Métodos de acceso getters y setters.
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public double getToneladasProducidas() {
        return toneladasProducidas;
    }

    public void setToneladasProducidas(double toneladasProducidas) {
        this.toneladasProducidas = toneladasProducidas;
    }

    /**
     * Agrega un trabajador al centro (composición).
     * @param persona Persona que se quiere agregar.
     */
    public void agregarTrabajador(Persona persona) {
        trabajadores.add(persona);
    }
    public List<Persona> getTrabajadores() {
        return trabajadores;
    }

    /**
     * Muestra en consola la información de los Centros de Cultivo de forma legible.
     * @return texto con los datos del Centro.
     */
    @Override
    public String toString() {
        return "Nombre=  " + nombre + "\n" +
                "Comuna= " + comuna + "\n" +
                "Toneladas Producidas= " + toneladasProducidas +
                "\n";
    }
}

