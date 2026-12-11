/**
 * Modela un envio internacional 
 * 
 * @author Ximena Vidals
 * @version 1.1
 */

public class EnvioInternacional extends Envio implements Asegurable {
	
	/** El pais de destino del envio*/
    private String paisDestino;

    /** El cargo por aduana que se aplicará al envío */
    private double cargoAduana;

    /**
     * Constructor EnvioInternacional
     * @param codigo el codigo del envio
     * @param pesoKg el peso en Kg del envio
     * @param tarifaBase la tarifa base del envio
     * @param paisDestino el pais de destino del envio
     * @param cargoAduana el cargo por aduana que se aplicara 
     */
    public EnvioInternacional(String codigo, double pesoKg, double tarifaBase,
                              String paisDestino, double cargoAduana) {
        super(codigo, pesoKg, tarifaBase);

        if (paisDestino == null || paisDestino.trim().isEmpty()) {
            this.paisDestino = "No especifico pais de envio";
        } else {
            this.paisDestino = paisDestino.trim();
        }

        if (cargoAduana >= 0) {
            this.cargoAduana = cargoAduana;
        } else {
            this.cargoAduana = 0.0;
        }
    }

    /**
     * Regresa el pais de destino
     * @return el pais de destino del envio 
     */
    public String getPaisDestino() {
        return paisDestino;
    }

    /**
     * Regresa el cargo por aduana 
     * @return cargo por aduana que se aplicara al envio
     */
    public double getCargoAduana() {
        return cargoAduana;
    }

    /**
     * Regresa el costo yel cargo por aduana
     * @return el costo mas el cargo por aduana 
     */
    @Override
    public double calcularCosto() {
        return super.calcularCosto() + cargoAduana;
    }

    /**
     * Regresa informacion del paquete
     * @return informacion del paquete con "Internacional " seguido del pais al que se enviara y al final el cargo por aduana 
     */
    @Override
    public String toString() {
        return "[Internacional -> " + paisDestino + "] " + super.toString()
                + " | aduana: " + cargoAduana;
    }

    /**
     * Regresa 10% del costo
     * @return 10% del costo del envio o 1000 si el costo base es 0
     */
    @Override
    public double calcularMontoCobertura() {
        double costoBase = calcularCosto();
        if (costoBase > 0.0) {
            return costoBase * 0.10;
        } else {
            return 1000.0;
        }
    }
}