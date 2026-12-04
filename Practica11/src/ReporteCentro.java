/**
 * Programa de consola para procesar pesos diarios recibidos por linea de comandos.
 *
 * @author Ximena Vidals
 * @version 1.1
 */
public class ReporteCentro {

    /**
     * Punto de entrada por linea de comandos.
     *
     * @param args Argumentos esperados: {@code <nombreCentro> <peso1> [peso2 ...]}.
     */
    public static void main(String[] args) {
        // Requerimiento 3.1: 
        // Validar que args tenga al menos 2 elementos; si no, imprimir un
        // mensaje claro de uso.
        if (args == null || args.length < 2) {
        System.out.println("Se requiere el nombre del centro y al menos un peso diario :)");
        System.out.println("Uso: java -cp bin ReporteCentro <nombreCentro> <peso1> [peso2 ...]");
        System.out.println("Ejemplo: java -cp bin ReporteCentro Norte 12.0 15.5 14.0 18.5 15.0");
        return;
        }
        // Requerimiento 3.2: 
        // Tomar args[0] como nombre del centro, convertir los parametros 
        // restantes (desde args[1]) a un double[], reutilizar el
        // metodo de promedio de AnalisisCarga e imprimir centro, dias, carga
        // total y promedio diario.
        String nombreCentro = args[0];
        double[] pesos = new double[args.length - 1];
        double total = 0.0;

        for (int i = 1; i < args.length; i++) {
            pesos[i - 1] = Double.parseDouble(args[i]);
            total = total + pesos[i - 1];
        }

        double promedio = AnalisisCarga.promedio(pesos);

        System.out.println("Centro: " + nombreCentro);
        System.out.println("Dias recibidos: " + pesos.length);
        System.out.println("Carga total: " + total + " kg");
        System.out.println("Promedio diario: " + promedio + " kg");
    }
}
