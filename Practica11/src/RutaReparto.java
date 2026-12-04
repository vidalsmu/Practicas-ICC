/**
 * Modela una ruta de reparto encapsulando su clave, ciudad destino y un arreglo
 * con las cargas diarias registradas en kilogramos.
 *
 * @author Ximena Vidals 
 * @version 1.1
 */
public class RutaReparto {

    // ATRIBUTOS
    // Declara aqui los atributos necesarios
    private String clave; 
    private String destino;
    private double[] cargasDiarias; 

    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.1: 
    // Constructor que recibe clave, destino y arreglo double[] de cargas,
    // Agrega los metodos de consulta para los atributos 

    /**
     * Recibe la clave, destino y arreglo double[] de cargas
     * @param clave Identificador de la ruta 
     * @param destino Ciudad de destino
     * @param cargasDiarias Los pesos (kilogramos) registrados en la ruta 
     */
    public RutaReparto(String clave, String destino, double[] cargasDiarias) {
        this.clave = clave;
        this.destino = destino;
        this.cargasDiarias = cargasDiarias;
    }

    /**
     * Regresa la clave
     * @return Regresa la clave 
     */
    public String getClave() {
        return clave;
    }

    /**
     * Regresa la ciudad de destino
     * @return Regresa la ciudad de destino
     */
    public String getDestino() {
        return destino;
    }

    /**
     * Regresa los pesos de la ruta 
     * @param dia dia 
     * @return Regresa los pesos de la ruta por dia o 0.0 si dia o cargas es null
     */
    public double getPesoDia(Dia dia) {
        if (dia == null || cargasDiarias == null) {
            return 0.0;
        }
        int indice = dia.ordinal();
        if (indice < 0 || indice >= cargasDiarias.length) {
            return 0.0;
        }
        return cargasDiarias[indice];
    }


    // Requerimiento 2.2: 
    // Metodo que regresa la carga total semanal de la ruta y metodo que
    // regresa su promedio diario reutilizando AnalisisCarga.
    /**
     * Regresa la carga total semanal de la ruta y su promedio diario con AnalisisCarga
     * @return la carga total semanal o 0.0 si cargasDiarias es null
     */
    public double cargaTotal() {
    if (cargasDiarias == null) {
        return 0.0;
    }
    double total = 0.0;
    for (int i = 0; i < cargasDiarias.length; i++) {
        total += cargasDiarias[i];
    }
    return total;
    }


    /**
     * Calcula el promedio diario de carga de la ruta 
     * @return promedio diario de carga 
     */
    public double promedioDiario() {
        return AnalisisCarga.promedio(cargasDiarias);
    }


    // Requerimiento 2.3: 
    // Metodo para generar una cadena (String) que incluya clave, destino y total
    // semanal (por ejemplo: "Ruta-0, destino: Monterrey, total carga: 62.0").
    @Override
    public String toString() {
    return clave + ", destino: " + destino + ", total carga: " + cargaTotal();
    }    

}

