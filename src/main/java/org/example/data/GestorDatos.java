package org.example.data;
import org.example.model.CentroCultivo;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * La clase {@code GestorDatos} pertenece al paquete <b>data</b> y se  encarga de leer y
 * procesar información desde archivos externos.
 *
 * <p> Su principal responsabilidad es cargar datos desde un archivo .txt
 * , convertir cada línea en un objeto {@link CentroCultivo} y
 * almacernarlos en una colección.</p>
 *
 * <p> Esta clase implementa manejo de excepciones con <i>try-catch</i> y
 * valida errores de formato en los datos numéricos</p>
 *
 * @author Monica figueroa
 * @version 1.0
 */
public class GestorDatos {
    /**
     * Lee un archivo de texto plano y crea una lista
     * de objetos {@link CentroCultivo}.
     * <p> Cada línea se transforma en un objeto {@code CentroCultivo}
     * que luego se agrega a un {@code ArrayList}.</p>
     * Maneja internamente las excepciones de lectura.
     *
     * @param rutaArchivo Ruta al archivo .txt.
     * @return Lista de objetos {@link CentroCultivo}.
     */
    public List<CentroCultivo>cargarCentros(String rutaArchivo) {
        //Se crea la lista que almacenará los objetos.
        List<CentroCultivo> listaCentros = new ArrayList<>();

        //Se usa try-with resources para asegurar que el BufferReader se cierre.
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            //Variable que almacena cada línea leída del archivo.
            String linea;
            //Lee el archivo línea por línea.
            while ((linea = br.readLine()) != null) {
                //Ignora líneas vacías.
                if (linea.trim().isEmpty()) continue;
                //Separa los datos con .split(";").
                String[] partes = linea.split(";");
                //Verifica que la línea tenga tres partes.
                if (partes.length == 3) {
                    String nombre = partes[0].trim();
                    String comuna = partes[1].trim();
                    if (nombre.isEmpty() || comuna.isEmpty()) continue;
                    try {
                        //Convierte la tercera parte a double porque representa toneladas producidas.
                        double toneladasProducidas = Double.parseDouble(partes[2].trim());
                        //Se crean objetos con estas partes.
                        CentroCultivo centro = new CentroCultivo(nombre, comuna, toneladasProducidas);
                        //Se agrega el objeto a la lista.
                        listaCentros.add(centro);
                    } catch (NumberFormatException e) {
                        //Este bloque maneja el error al convertir texto a número (double).
                        System.err.println("Error: valor numerico invalido en la linea: " + linea);
                    }
                }
            }
        } catch (IOException e) {
        //Este bloque maneja el error si surge un problema al leer el archivo.
            System.err.println("No se pudo leer el archivo: " + e.getMessage());
        }
        return listaCentros;
    }
}
