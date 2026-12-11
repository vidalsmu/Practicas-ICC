/**
 * Contrato para elementos del sistema de mensajeria que cuentan con cobertura ante siniestros y pueden calcular su monto asegurables
 * 
 * @author Ximena Vidals
 * @version 1.1
 */

public interface Asegurable {

    /**
     * cuanto sera de la cobertura
     * @return monto de cobertura en pesos
     */
    double calcularMontoCobertura();
}