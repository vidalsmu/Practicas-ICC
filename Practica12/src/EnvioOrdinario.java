/**
 * Modela un envio ordinario con plazo estimado en dias y posible descuento por
 * entrega en sucursal.
 *
 * @author Ximena Vidals
 * @version 1.1
 */
public class EnvioOrdinario extends Envio {

    // ATRIBUTOS
    // Declara aqui los atributos especificos indicados en el diagrama.

    /** Dias en los que se estima su entrega */
    private int diasEstimados;

    /** Fue o no entregado en la sucursal */
    private boolean entregaEnSucursal;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.3:
    // - Constructor EnvioOrdinario(String codigo, double pesoKg, double tarifaBase,
    //   int diasEstimados, boolean entregaEnSucursal).

    /** 
     * Constructor envio ordinario
     * @param codigo codigo del envio
     * @param pesoKg el peso del envio
     * @param tarifaBase tarifa base del envio
     * @param diasEstimados dias estimados del envio
     * @param entregaEnSucursal se entrego o no en la sucursal
     */
    public EnvioOrdinario(String codigo, double pesoKg, double tarifaBase, int diasEstimados, boolean entregaEnSucursal) {

        super(codigo, pesoKg, tarifaBase);

        if(diasEstimados >= 1){
            this.diasEstimados = diasEstimados;
        } else
            this.diasEstimados = 1; 

        this.entregaEnSucursal = entregaEnSucursal;
    }

    // - Metodos de consulta (getters) correspondientes.
    /**
     * Regresa los dias estimados de entrega 
     * @return días estimados de entrega */
    public int getDiasEstimados() {
        return diasEstimados;
    }

    /**
     * Regresa si se entro o no en sucursal 
     *  @return true si se entrega en sucursal */
    public boolean isEntregaEnSucursal() {
        return entregaEnSucursal;
    }

    // - Sobrescritura de calcularCosto() (descuento del 15% en sucursal) y toString().

    /**
     * Regresa la sobrescritura del costo 
     * @return costo calculado con 15% de descuento si es entrega en sucursal
     */
    @Override
    public double calcularCosto() {
        double costo = super.calcularCosto();
        if (entregaEnSucursal) {
            costo = costo * 0.85;
        }
        return costo;
    }



    /**
     * Regresa informacion del envio 
     *  @return si el envio es ordinario regresa [Ordinario] antes de la descripcion heredada*/
    @Override
    public String toString() {
        return "[Ordinario]" + super.toString();
    }

}
