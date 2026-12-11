/**
 * Modela una sucursal del centro de mensajeria que administra un conjunto de
 * envios registrados e imprime fichas de resumen.
 *
 * @author Ximena Vidals
 * @version 1.1
 */
public class CentroMensajeria {

    // ATRIBUTOS
    // Declara aqui los atributos mostrados en el diagrama de clases

    /** nombre de la sucursal en que estan registrados los paquetes*/
    private String nombreSucursal;

    /** lote de paquetes almacenados en un arreglo*/
    private Envio[] envios; 

    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.1:
    // - Constructor CentroMensajeria(String nombreSucursal, Envio[] envios).
    // - calcularTotalEnvios() sumando el costo de todos los envios no nulos.

    /**
     * Constructor centro mensajeria 
     * @param nombreSucursal nombre de la sucursal 
     * @param envios arreglo con los paquetes
     */
    public CentroMensajeria(String nombreSucursal, Envio[] envios) {
        if (nombreSucursal == null || nombreSucursal.trim().isEmpty()) {
            this.nombreSucursal = "Sucursal sin nombre";
        } else {
            this.nombreSucursal = nombreSucursal.trim();
        }

        if (envios == null) {
            this.envios = new Envio[0];
        } else {
            this.envios = envios;
        }
    }

    /**
     * Regresa nombre de la sucursal
     * @return el nombre de la sucursal
     */
    public String getNombreSucursal() {
        return nombreSucursal;
    }

    /**
     * Regresa arreglo envios
     * @return arreglo envios 
     */
    public Envio[] getEnvios() {
        return envios;
    }

    /**
     * Regresa el total de envios
     * @return total de envios 
     */
    public double calcularTotalEnvios() {
        double total = 0.0;
        for (int i = 0; i < envios.length; i++) {
            if (envios[i] != null) {
                total += envios[i].calcularCosto();
            }
        }
        return total;
    }

    // Requerimiento 2.2:
    // - asegurarExpressPendientes() activando el seguro fragil en los envios
    //   urgentes pendientes que cumplan la politica de peso y devolviendo el total
    //   asegurado.

    /**
     * Regresa los paquetes asegurados 
     * @return paquetes asegurados 
     */
    public int asegurarExpressPendientes() {
        int asegurados = 0;
        for (int i = 0; i < envios.length; i++) {
            Envio actual = envios[i];
            if (actual != null && !actual.isEntregado() && actual instanceof EnvioExpress) {
                EnvioExpress express = (EnvioExpress) actual;
                if (express.activarSeguroFragil(true)) {
                    asegurados++;
                }
            }
        }
        return asegurados;
    }

    // Requerimiento 4.1:
    // - imprimirFichas(Imprimible[] elementos) mostrando la sucursal, imprimiendo
    //   la ficha de cada elemento no nulo y devolviendo cuantas fichas se imprimieron.

    /**
     * Imprime la ficha de cada elemento no nulo y devuelve cuantas fichas se imprimieron
     * @param elementos arreglo de elementos imprimibles
     * @return numero de fichas impresas
     */
    public int imprimirFichas(Imprimible[] elementos) {
        System.out.println("Sucursal: " + this.nombreSucursal);
        if (elementos == null) {
            return 0;
        }
        int contador = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                System.out.println(elementos[i].generarFicha());
                contador++;
            }
        }
        return contador;
    }
}
