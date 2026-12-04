/**
 * Administra un conjunto de rutas de reparto construidas a partir de arreglos
 * paralelos de claves y destinos junto con una matriz de cargas diarias.
 *
 * @author Ximena Vidals 
 * @version 1.1
 */
public class CentroDistribucion {

    // ATRIBUTOS
    // Declara aqui los atributos necesarios para representar 
    // al centro y sus rutas.
    private String nombreCentro;
    private RutaReparto[] rutas;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.4: 
    // Constructor que recibe el nombre del centro, el arreglo de claves,
    // el arreglo de destinos y la matriz de cargas, 
    // y construye cada ruta considerando los mismos indices; 
    // Agrega los metodos de consutla para los atributos de tu clase
    /**
     * Recibe el nombre del centro, el arreglo de claves, el arreglo de destinos y la matriz de cargas
     * @param nombreCentro nombre del centro
     * @param claves arreglo de claves
     * @param destinos arreglo de destinos
     * @param cargas matriz de cargas
     */
    public CentroDistribucion(String nombreCentro, String[] claves, String[] destinos, double[][] cargas) {
        this.nombreCentro = nombreCentro;

        if (cargas != null) {
            this.rutas = new RutaReparto[cargas.length];
            for (int i = 0; i < cargas.length; i++) {
                String clave = (claves != null && i < claves.length) ? claves[i] : null;
                String destino = (destinos != null && i < destinos.length) ? destinos[i] : null;
                this.rutas[i] = new RutaReparto(clave, destino, cargas[i]);
            }
        } else {
            this.rutas = new RutaReparto[0];
        }
    }
    /**
     * Regresa nombre del centro
     * @return Nombre del centro 
     */
    public String getNombreCentro() {
        return nombreCentro;
    }

    /**
     * Regresa cantidad de rutas
     * @return Cantidad de rutas o 0 si es null
     */
    public int getCantidadRutas() {
        if (rutas == null) {
            return 0;
        }
        return rutas.length;
    }

    /**
     * Regresa indice 
     * @param indice indice 
     * @return Ruta reparto o null si rutas es nul o indice es mejor a 0 o indice es mayor o igual a rutas.length 
     */
    public RutaReparto getRuta(int indice) {
        if (rutas == null || indice < 0 || indice >= rutas.length) {
            return null;
        }
        return rutas[indice];
    }

    // Requerimiento 2.5: 
    // Metodo que recibe una clave (String), busca la ruta correspondiente
    // y regresa su indice (o -1 si no existe).
    /**
     * Recibe una clave, busca la ruta y regresa su indice o -1 si no existe 
     * @param clave clave String
     * @return el indice o -1 si no existe 
     */
    public int buscarPorClave(String clave) {
        if (rutas == null || clave == null) {
            return -1;
        }
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null && clave.equals(rutas[i].getClave())) {
                return i;
            }
        }
        return -1;
    }

    // Requerimiento 2.6: 
    // Metodo que recibe un Dia y regresa la suma de ese dia en todas las rutas,
    // y metodo que regresa el objeto RutaReparto con mayor carga semanal.
    /**
     * Recibe un dia y regresa ese dias en todas las rutas
     * @param dia dia
     * @return regresa la suma total de las rutas o 0.0 si rutas o dia es null
     */
    public double totalDia(Dia dia) {
        if (rutas == null || dia == null) {
            return 0.0;
        }
        double total = 0.0;
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                total = total + rutas[i].getPesoDia(dia);
            }
        }
        return total;
    }

    /**
     * Regresa la ruta con mayor carga semanal
     * @return la ruta con mayor carga o null si rutas es null
     */
    public RutaReparto rutaMayorCarga() {
        if (rutas == null) {
            return null;
        }
        RutaReparto mayor = null;
        for (int i = 0; i < rutas.length; i++) {
            if (rutas[i] != null) {
                if (mayor == null || rutas[i].cargaTotal() > mayor.cargaTotal()) {
                    mayor = rutas[i];
                }
            }
        }
        return mayor;
    }

    // Requerimiento 4.1: 
    // (Reto) Metodo sin parametros que regresa un nuevo arreglo RutaReparto[]
    // ordenado de mayor a menor carga semanal 

    /**
     * Regresa un nuevo arreglo con las rutas ordenadas de mayor a menor y si rutas es null regresa RutaReparto[0]
     * @return rutas ordenadas o un arreglo vacio si rutas es null
     */
    public RutaReparto[] rutasOrdenadasPorCarga() {
        if (rutas == null) {
            return new RutaReparto[0];
        }

        int cantidad = 0;
        for (int i = 0; i < rutas.length; i = i + 1) {
            if (rutas[i] != null) {
                cantidad = cantidad + 1;
            }
        }

        RutaReparto[] rutasOrdenadas = new RutaReparto[cantidad];
        int indice = 0;
        for (int i = 0; i < rutas.length; i = i + 1) {
            if (rutas[i] != null) {
                rutasOrdenadas[indice] = rutas[i];
                indice = indice + 1;
            }
        }

        for (int p = 0; p < rutasOrdenadas.length - 1; p = p + 1) {
            for (int j = 0; j < rutasOrdenadas.length - 1 - p; j = j + 1) {
                if (rutasOrdenadas[j].cargaTotal() < rutasOrdenadas[j + 1].cargaTotal()) {
                    RutaReparto temp = rutasOrdenadas[j];
                    rutasOrdenadas[j] = rutasOrdenadas[j + 1];
                    rutasOrdenadas[j + 1] = temp;
                }
            }
        }

        return rutasOrdenadas;
    }
    }

