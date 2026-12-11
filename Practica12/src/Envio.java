/**
 * Modela un envio postal base del sistema de mensajeria.
 *
 * @author Ximena Vidals
 * @version 1.1
 */
public class Envio implements Imprimible {

    // ATRIBUTOS
    // Declara aqui los atributos mostrados en el diagrama de clases.
    /** Codigo identificador del envío */
    private String codigo;

    /** Peso en Kg del envío */
    private double pesoKg;

    /** Tarifa base del envio */
    private double tarifaBase;

    /** El envio ya fue o no entregado */
    private boolean entregado;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.1:
    // - Constructor Envio(String codigo, double pesoKg, double tarifaBase)
    //   con las validaciones de pesoKg y tarifaBase e inicializacion del estado
    //   de entrega.

    /** 
     * Constructor envio
     * @param codigo codigo del envio
     * @param pesoKg peso en kg del envio
     * @param tarifaBase tarifa base del envio 
     */
    public Envio(String codigo, double pesoKg, double tarifaBase) {
        if (codigo == null || codigo.trim().isEmpty()){
            this.codigo = "SIN-CODIGO";
        } else {
            this.codigo = codigo;
        }

        if (pesoKg > 0) { 
            this.pesoKg = pesoKg;
        } else {
            this.pesoKg = 1.0;
        }

        if(tarifaBase >= 0) {
            this.tarifaBase = tarifaBase;
        } else {
            this.tarifaBase = 0.0;
        }

        this.entregado = entregado;
    }
    // - Metodos de consulta (getters) siguiendo las convenciones del curso.

    /** 
     * Regresa el codigo de envio 
     * @return el codigo del envío */
    public String getCodigo(){
        return codigo;
    }

    /**
     * Regresa el peso en Kg
     * @return el peso en Kg del envio */
    public double getPesoKg() {
        return pesoKg;
    }

    /**
     * Regresa la tarifa base
     * @return la tarifa base */
    public double getTarifaBase() {
        return tarifaBase;
    }

    /** 
     * Regresa si el paquete esta o no entregado 
     * @return si el paquete ya fue o no entregado */
    public boolean isEntregado(){
        return entregado;
    }



    // - marcarEntregado() y toString().
    /**
     * Regresa true o false si el envio esta o no entregado
     * @return false si no esta entregado y true si ya fue entregado
     */
    public boolean marcarEntregado() {
        if (entregado) {
            return false;
        }
        entregado = true;
        return true;
    }

    // Requerimiento 1.2:
    // - calcularCosto() considerando tarifaBase + (pesoKg * 12.0).
    /**
     * Regresa el costo considerando la tarifa base y el peso
     * @return el costo considerando la tarifa base y su peso
     */
    public double calcularCosto(){
        return tarifaBase + (pesoKg * 12.0);
    }

    /**
     * Regresa informacion sobre el envio
     * @return informacion sobre el envío
     */ 
    @Override 
    public String toString() {
        return "Envio " + codigo + " | " + pesoKg + " kg | tarifa: " + tarifaBase + " | " + (entregado ? "entregado" : "pendiente");
    }

    // Requerimiento 4.1:
    // - Integrar el contrato Imprimible e implementar generarFicha().
    /**
     * Regresa la ficha del envio
     * @return ficha de envio 
     */
    @Override 
    public String generarFicha() {
    String estadoEntrega = "No";
    if (entregado) {
        estadoEntrega = "Si";
    }
    return "[FICHA ENVIO] Codigo: " + codigo
            + " | Peso: " + pesoKg + " kg"
            + " | Entregado: " + estadoEntrega;
    }
}
