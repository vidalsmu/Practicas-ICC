/**
 * Modela un envio urgente con despacho prioritario y seguro opcional para
 * contenido fragil.
 *
 * @author Ximena Vidals
 * @version 1.1
 */
public class EnvioExpress extends Envio implements Asegurable {

    // ATRIBUTOS
    // Declara aqui el atributo especifico indicado en el diagrama.

    /** El envio necesita o no seguro por ser fragil*/
    private boolean seguroFragil;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.4:
    // - Constructor EnvioExpress(String codigo, double pesoKg, double tarifaBase).
    /**
     * Constructor envio express
     * @param codigo codigo del envio
     * @param pesoKg peso en Kg del envio
     * @param tarifaBase tarifa base del envio 
     */
    public EnvioExpress(String codigo, double pesoKg, double tarifaBase){
        super(codigo, pesoKg, tarifaBase);
        this.seguroFragil = false;
    }
    // - activarSeguroFragil(boolean activar) validando el limite de peso (25.0 kg)
    //   y metodo de consulta del seguro.
    /**
     * Regresa true si el seguro es fragil
     * @return true si el seguro es fragil 
     */
    public boolean isSeguroFragil() {
        return seguroFragil;
    }

    /** 
     * Activa el seguro si es fragil
     * @param activar true para activar el seguro si el peso es menor o igual que 25, false para desactivarlo
     * @return true si si es fragil, false si no es fragil
     */
    public boolean activarSeguroFragil(boolean activar) {
        if (activar && getPesoKg() > 25.0) {
            return false;
        }
        this.seguroFragil = activar;
        return true;
    }
    // - Sobrescritura de calcularCosto() (+50.0 urgente, +30.0 si hay seguro) y toString().
    /**
     * Sobreescribe calcular costo y toString
     * @return costo base más $50 por envio prioritario, costo base mas $30 si tiene seguro fragil
     */
    @Override
    public double calcularCosto() {
        double costo = super.calcularCosto() + 50.0;
        if (seguroFragil) {
            costo = costo + 30.0;
        }
        return costo;
    }

    /**
     * Descripcion del envio
     * @return descripción heredada con [Express] antes e indicando si tiene seguro frágil
     */
    @Override
    public String toString() {
        String estadoSeguro = seguroFragil ? "con seguro fragil" : "sin seguro fragil";
        return "[Express] " + super.toString() + " | " + estadoSeguro;
    }

    // Requerimiento 4.2:
    // - Implementar Asegurable con calcularMontoCobertura() (5000.0 o 0.0).
    /**
     * Regresa 5000 si el seguro es activo o 0 si no es activo
     * @return 5000 si el seguro esta activo o 0 si no
     */
    @Override
    public double calcularMontoCobertura() {
        if (seguroFragil) {
            return 5000.0;
        } else {
            return 0.0;
        }
    }
}
