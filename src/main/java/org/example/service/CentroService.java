package org.example.service;
import org.example.model.CentroCultivo;
import java.util.ArrayList;
import java.util.List;

/**
 * La clase {@code CentroService} pertenece al paquete <b> service</b>
 * y contiene la lógica de negocio sobre la colección de objetos
 * {@link CentroCultivo}.
 *
 * <p> Aquí se implementa operaciones como filtrado, búsquedas y
 * procesamiento de datos, manteniendo el principio de separación de
 * responsabilidades</p>
 *
 * <p> La clase Main delega sus operaciones en este servicio para
 * mantener una arquitectura modular y profesional</p>
 *
 * @author Monica Figueroa
 * version 1.0
 */
public class CentroService {

    /**
     * Filtra centros cuya producción, en toneladas, sea mayor a 1500.
     * @param lista Lista de cetros.
     * @param minimoProduccion Producción mínima.
     * @return Lista de centros que superan el valor indicado.
     */
    public List<CentroCultivo>filtrarPorProduccion(List<CentroCultivo>lista, double minimoProduccion) {

        List<CentroCultivo> filtrados = new ArrayList<>();
        if (lista == null) return filtrados;
        for (CentroCultivo c : lista) {
            if (c.getToneladasProducidas() > minimoProduccion) {
                filtrados.add(c);
            }
        }
        return filtrados;
    }

    /**
     * Calcula la suma de toneladas producidas por todos los
     * centros de la lista.
     * @param lista Lista de centros.
     * @return Total de toneladas
     */
    public double calcularProduccionTotal(List<CentroCultivo>lista) {
        double total = 0;
        if (lista == null) return total;
        for (CentroCultivo c : lista) {
            total += c.getToneladasProducidas();
        }
        return total;
    }

}
