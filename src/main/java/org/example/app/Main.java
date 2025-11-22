package org.example.app;
import org.example.data.GestorDatos;
import org.example.model.*;
import org.example.service.CentroService;
import java.util.List;

/**
 * Clase principal del sistema SalmonttAppSumativa2.
 * <p>
*  Esta clase muestra:
 * </p>
 * <ul>
 *     <li> Carga de centros de cultivo desde un archivo
 *     .txt mediante {@link GestorDatos}</li>
 *     <li> Recorrido e impresión de una lista de objetos ({@code List<CentroCultivo>})</li>
 *     <li> Filtrado de centros según toneladas producidas usando {@link CentroService}</li>
 *     <li> Demostración de concepto de composición con {@link Persona}, {@link Direccion} y {@link Contrato}</li>
 * </ul>
 * @author Monica Figueroa
 * @version 1.0
 */
public class Main {

    /**
     * Método principal que ejecuta el programa.
     * Ejecuta la carga de datos, impresión general y filtrado.
     */
    public static void main(String[] args) {

        //Crea instancias de las clases que manejan datos.
        GestorDatos gestor = new GestorDatos();
        CentroService service = new CentroService();
        //Cargar los centros y ruta del archivo.
        List<CentroCultivo> listaCentros = gestor.cargarCentros("src/main/resources/centros.txt");

        System.out.println("===LISTADO COMPLETO DE CENTROS DE CULTIVO===\n");
        if (listaCentros.isEmpty()) {
            System.out.println("No se encontraron centros en el archivo.\n");
        } else {
            for (CentroCultivo c : listaCentros) {
                System.out.println(c);
            }
        }

        System.out.println("\n===CENTROS CON PRODUCCION > A 1500 TONELADAS===");
        List<CentroCultivo> filtrados = service.filtrarPorProduccion(listaCentros, 1500);
        if (filtrados.isEmpty()) {
            System.out.println("No se encontraron centros con más de 1500 toneladas.");
        } else {
            for (CentroCultivo c : filtrados) {
            System.out.println(c);
            }
        }

        System.out.println("===PRODUCCION TOTAL===\n");
        double total = service.calcularProduccionTotal(listaCentros);
        System.out.println("Total: " + total + " toneladas");



        System.out.println("\n===DEMOSTRACION COMPOSICION===");
            Direccion dir1 = new Direccion("Calle Los Pinos", "500", "Puerto Varas"
                    , "Puerto Varas", "Puerto de Los Lagos", "5550000" );
            Direccion dir2 = new Direccion("Calle Caupolicán", "2600", "Puerto Montt"
                    , "Puerto Montt", "Region de Los Rios", "5480000");
        Direccion dir3 = new Direccion("Camino Real", "50", "Puerto Varas"
                , "Puerto Varas", "Region de Los Lagos", "5550000");

        Contrato cont1 = new Contrato("Indefinido", "Encargada de RRHH & Remuneraciones", 1800000);
        Contrato cont2 = new Contrato("Indefinido", "Supervisor de mantención de planta", 900000);
        Contrato cont3 = new Contrato("Indefinido", "Analista de control de calidad", 1200000);

        Persona per1 = new Persona("Ximena", "Molina", "9.258.123-k", "ximena.molina@salmontt.cl"
                , "+56 9 7896 2356", dir1, cont1 );
        Persona per2 = new Persona("Pedro", "Bujes", "20.956.723-2", "pdre.bujes@salmontt.cl"
                , "+56 9 5462 7892", dir2, cont2 );
        Persona per3 = new Persona("Diego", "Pereira", "8.265.478-9", "diego.pereira@salmontt.cl"
                , "+56 9 2546.5546", dir3, cont3 );

        //Asignar trabajadores al primer centro
        if (!listaCentros.isEmpty()) {
            CentroCultivo primerCentro = listaCentros.get(0);

            primerCentro.agregarTrabajador(per1);
            primerCentro.agregarTrabajador(per2);
            primerCentro.agregarTrabajador(per3);

            System.out.println("\nTrabajadores del centro: " + primerCentro.getNombre());

            for (Persona p : primerCentro.getTrabajadores()) {
                System.out.println(p);
            }
        } else {
            System.out.println("No hay centros disponibles para asignar trabajadores");
        }
    }
}
