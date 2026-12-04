/**
 * Utilidad para analizar matrices bidimensionales de cargas semanales
 * despachadas por distintas rutas de reparto.
 *
 * @author Ximena Vidals 
 * @version 1.1
 */
public class AnalisisCarga {

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.1: 
    // Metodo que recibe un arreglo double[] y regresa su promedio aritmetico
    // (0.0 si el arreglo es null o esta vacio).
    /**
     * Calcula el promedio aritmetico de un arreglo de pesos
     * @param pesos Arreglo con los pesos de cada ruta
     * @return El promedio aritmetico o 0.0 si el arreglo es un null o esta vacio
     */
    public static double promedio(double[] pesos) {
        if (pesos == null || pesos.length == 0) {
            return 0.0;
        }
        double suma = 0.0;
        for (int i = 0; i < pesos.length; i++) {
            suma = suma + pesos[i];
        }
        return suma / pesos.length;
    }

    // Requerimiento 1.2: 
    // Metodo que recibe una matriz double[][] y regresa un arreglo double[]
    // con el promedio de cada fila (o un arreglo vacio si es null).
    /**
     * Recibe una matriz double[][] y regresa un arreglo double[] con el promedio de cada fila o uno vacio si es null
     * @param cargas cargas
     * @return El promedio 
     */
    public static double[] promedios(double[][] cargas) {

        if(cargas == null) {
            return new double[0];
        }

        double[] promedios = new double[cargas.length];
        for (int i = 0; i < cargas.length; i++) {
            promedios[i] = promedio(cargas[i]);
        }
        return promedios;
    }


    // Requerimiento 1.3: 
    // Metodo que recibe una matriz double[][] y un Dia, 
    // para regresar la suma de esa columna (0.0 si la matriz o
    // el dia son null, o si la columna esta fuera de rango).

    /**
     * Recibe una matriz y un dia para regresar la suma de esa columna o 0.0 si la matriz o el dia son null o la columna esta fuera de rango
     * @param cargas cargas
     * @param dia dia
     * @return total 
     */
    public static double totalDia(double[][] cargas, Dia dia) {
        if (cargas == null || dia == null) {
            return 0.0;
        }
        int columna = dia.ordinal();
        double total = 0.0;

        for (int i = 0; i < cargas.length; i++) {
            if (cargas[i] != null && columna < cargas[i].length) {
                total = total + cargas[i][columna];
            }
        }
        return total;
    }

    // Requerimiento 1.4: 
    // Metodo que recibe una matriz double[][] y regresa el indice de la fila
    // con mayor carga semanal acumulada (-1 si es null o sin datos).
    /**
     * Recibe una matriz y regresa el indice de la fila con mayor carga semanal y si es null o sin datos regresa -1
     * @param cargas cargas
     * @return indice de la fila con mayor carga o -1 si es null o sin datos
     */
    public static int rutaMayorCarga(double[][] cargas){

        if(cargas == null || cargas.length == 0){
            return -1;
        }

        int indiceMayor = -1;
        double sumaMayor = 0.0;

        for(int i = 0; i < cargas.length; i++){
            if (cargas[i] == null){
                continue;
            }

            double suma = 0.0;
            for(int j = 0; j < cargas[i].length; j++){
                suma = suma + cargas[i][j];
            }
            if (indiceMayor == -1 || suma > sumaMayor) {
                indiceMayor = i;
                sumaMayor = suma;
            }
        }
        return indiceMayor;
    }
    
}
