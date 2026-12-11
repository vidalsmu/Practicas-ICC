/**
 * Modela una motocicleta de reparto perteneciente a la flota ligera de la empresa.
 *
 * @author Ximena Vidals
 * @version 1.1
 */
public class MotoReparto extends UnidadReparto {

    // ATRIBUTOS
    // Declara aqui el atributo especifico indicado en el diagrama de la Parte 3.

    /** cilindraje en centimetros cubicos */
    private int cilindradaCc;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 3.1:
    // - Constructor MotoReparto(String claveUnidad, String conductor, int cilindradaCc)
    //   reutilizando la superclase y validando cilindradaCc >= 50 (125 en caso contrario).

    /**
     * Constructor MotoReparto
     * @param claveUnidad clave de la unidad
     * @param conductor conductor de la unidad
     * @param cilindradaCc cilindraje de la moto
     */
    public MotoReparto(String claveUnidad, String conductor, int cilindradaCc) {
        super(claveUnidad, conductor);
        if (cilindradaCc >= 50) {
            this.cilindradaCc = cilindradaCc;
        } else {
            this.cilindradaCc = 125;
        }
    }

    // - Metodo de consulta (getter) para cilindradaCc.
    /**
     * Regresa cilindraje
     * @return cilindraje de la moto en centimetros cubicos
     */
    public int getCilindradaCc() {
        return cilindradaCc;
    }

    // - Implementacion de calcularCostoRuta(double km): $3.5/km mas bono de $25.0
    //   si km > 15.0 (0.0 si km <= 0).
    /**
     * Regresa costo segun distancia 
     * @return costo total segun la distancia
     */
    @Override
    public double calcularCostoRuta(double km) {
        if (km <= 0) {
            return 0.0;
        }
        double costo = 3.5 * km;
        if (km > 15.0) {
            costo = costo + 25.0;
        }
        return costo;
    }

    // Requerimiento 4.1:
    // - Implementacion de generarFicha() siguiendo el formato de CamionetaReparto.

    /**
     * Genera la ficha de salida de la moto para impresion.
     *
     * @return Cadena con la ficha de la moto.
     */
    @Override
    public String generarFicha() {
        return "[FICHA UNIDAD] Moto " + this.claveUnidad
                + " | Conductor: " + this.conductor;
    }

    /**
     * Devuelve la representacion textual de la moto.
     *
     * @return Descripcion de la unidad.
     */
    @Override
    public String toString() {
        return "MotoReparto{clave=" + this.claveUnidad
                + ", conductor=" + this.conductor + "}";
    }
}

