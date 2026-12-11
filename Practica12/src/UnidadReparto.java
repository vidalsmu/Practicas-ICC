/**
 * Representa de forma abstracta una unidad de reparto de la flota operativa.
 *
 * @author Ximena Vidals
 * @version 1.1
 */
public abstract class UnidadReparto implements Imprimible {

    // ATRIBUTOS
    // Declara aqui los atributos comunes mostrados en el diagrama de la Parte 3.

    /** Clave identificadora*/
    protected String claveUnidad;

    /** Conductor asignado*/
    protected String conductor;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 3.1:
    // - Convierte esta clase en abstract.
    // - Constructor UnidadReparto(String claveUnidad, String conductor) validando
    //   los datos basicos y metodos de consulta (getters) correspondientes.

    /**
     * Constructor UnidadReparto
     * @param claveUnidad clave identificadora de la unidad
     * @param conductor conductor designado
     */
    public UnidadReparto(String claveUnidad, String conductor) {
        if (claveUnidad == null || claveUnidad.trim().isEmpty()) {
            this.claveUnidad = "SIN-CLAVE";
        } else {
            this.claveUnidad = claveUnidad.trim();
        }

        if (conductor == null || conductor.trim().isEmpty()) {
            this.conductor = "Sin conductor";
        } else {
            this.conductor = conductor.trim();
        }
    }

    /**
     * Regresa clave de la unidad 
     * @return clave de la unidad 
     */
    public String getClaveUnidad() {
        return claveUnidad;
    }

    /**
     * Regresa el conductor asignado a la unidad
     * @return conductor asignado a la unidad 
     */
    public String getConductor() {
        return conductor;
    }


    // - Metodo abstract calcularCostoRuta(double km).
    /**
     * Metodo para calcular el costo de la ruta 
     * @param km kilometros 
     * @return costo calculado de la ruta
     */
    public abstract double calcularCostoRuta(double km);



    // Requerimiento 3.2:
    // - Metodo estatico public static double calcularGastoFlota(UnidadReparto[] flota, double km).
    /**
     * Metodo para calcular el costo de gasto de la flota
     * @param flota arreglo con unidades de reparto .
     * @param km distancia recorrida en kilometros.
     * @return vasto total de la flota o 0.0 si el arreglo es nulo o vacio.
     */
    public static double calcularGastoFlota(UnidadReparto[] flota, double km) {
        if (flota == null) {
            return 0.0;
        }
        double total = 0.0;
        for (int i = 0; i < flota.length; i++) {
            if (flota[i] != null) {
                total = total + flota[i].calcularCostoRuta(km);
            }
        }
        return total;
    }

    // Requerimiento 4.1:
    // - Integrar el contrato Imprimible para que las subclases lo hereden.

}
