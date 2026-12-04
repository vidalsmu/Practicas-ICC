/**
 * Pruebas para las clases: Dia, AnalisisCarga, RutaReparto y
 * CentroDistribucion. 
 *
 * @author Ximena Vidals 
 * @version 1.1
 */
public class PruebaDistribucion {

    
    private static int pruebasExitosas = 0;
    private static int totalPruebas = 0;

    /**
     * Ejecuta las verificaciones de las Partes 1, 2 y 4, ademas de tu prueba propia.
     *
     * @param args Argumentos de linea de comandos.
     */
    public static void main(String[] args) {
        /* 
         * Completa cada bloque usando el metodo auxiliar verificar(...)
         *  conforme avances en la implementacion de cada inciso.
        */
        System.out.println("================================================================================");
        System.out.println("  ICC 2027-1 | VERIFICACION DE PRUEBAS: CENTRO DE DISTRIBUCION (PRACTICA 11)");
        System.out.println("================================================================================\n");

        // ---------------------------------------------------------------------
        // PARTE 1: ANALISIS TABULAR DE CARGAS (MATRIZ 2D Y ENUM DIA)
        // ---------------------------------------------------------------------
        System.out.println(">>> 1. PROBANDO ANALISIS TABULAR DE CARGAS (MATRIZ 2D):");
        double[][] cargas = {
            { 10.5, 12.0, 14.5, 11.5, 13.5 }, // Ruta-0: Suma = 62.0, Prom = 12.4
            { 20.5, 18.0, 22.5, 19.5, 21.5 }, // Ruta-1: Suma = 102.0, Prom = 20.4
            {  8.5,  9.0, 10.5, 11.5, 12.5 }  // Ruta-2: Suma = 52.0, Prom = 10.4
        };

        // Ejemplo de prueba para Parte 1:
        // double promR1 = ...; // Invoca aqui tu metodo de 1.1 con cargas[1]
        // verificar("[1.1a] Promedio de Ruta-1 == 20.4", Math.abs(promR1 - 20.4) < 1e-9, "Obtenido: " + promR1);

        // POR HACER — Implementa y verifica cada caso conforme resuelves los incisos:
        // [1.1a] Promedio de cargas[1] (Ruta-1) == 20.4 y cargas[0] (Ruta-0) == 12.4.
        double promedio1 = AnalisisCarga.promedio(cargas[1]);
        System.out.println("Prueba 1.1a: Promedio de cargas[1] (Ruta-1) -> " + promedio1 + " esperado 20.4");
        double promedio0 = AnalisisCarga.promedio(cargas[0]);
        System.out.println("Prueba 1.1a: Promedio de cargas[0] (Ruta-0) -> " + promedio0 + " esperado 12.4");

        verificar("[1.1a] Promedios de Ruta-1 (20.4) y Ruta-0 (12.4)",
                Math.abs(promedio1 - 20.4) < 1e-9 && Math.abs(promedio0 - 12.4) < 1e-9,
                "Ruta-1=" + promedio1 + ", Ruta-0=" + promedio0);


        // [1.1b] Promedio ante null o arreglo vacio == 0.0.
        double promedioNull = AnalisisCarga.promedio(null);
        System.out.println("Prueba 1.1b: Promedio null -> " + promedioNull + " esperado 0.0");
        double promedioVacio = AnalisisCarga.promedio(new double[0]);
        System.out.println("Prueba 1.1b: Promedio vacio -> " + promedioVacio + " esperado 0.0");

        verificar("[1.1b] Promedio 0.0 ante null o arreglo vacio",
                Math.abs(promedioNull - 0.0) < 1e-9 && Math.abs(promedioVacio - 0.0) < 1e-9,
                "null=" + promedioNull + ", vacio=" + promedioVacio);


        // [1.2]  Arreglo de promedios por fila == { 12.4, 20.4, 10.4 }.
        double[] pruebaMatriz = AnalisisCarga.promedios(cargas);
        System.out.print("Prueba 1.2: Prueba matriz -> {");
        for (int i = 0; i < pruebaMatriz.length; i++) {
        System.out.print(pruebaMatriz[i]);
        if (i < pruebaMatriz.length - 1) {
        System.out.print(", ");
            }
        }
        System.out.println("} esperado {12.4, 20.4, 10.4}");

        boolean promediosOk = pruebaMatriz != null && pruebaMatriz.length == 3
                && Math.abs(pruebaMatriz[0] - 12.4) < 1e-9
                && Math.abs(pruebaMatriz[1] - 20.4) < 1e-9
                && Math.abs(pruebaMatriz[2] - 10.4) < 1e-9;
        verificar("[1.2] Arreglo de promedios {12.4, 20.4, 10.4}", promediosOk, "Revisa promedios por fila");


        // [1.3a] Total de Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5.
        double totalMartes = AnalisisCarga.totalDia(cargas, Dia.MARTES);
        System.out.println("Prueba 1.3a: Total de dia martes " + totalMartes + " esperado 39.0");
        double totalMiercoles = AnalisisCarga.totalDia(cargas, Dia.MIERCOLES);
        System.out.println("Prueba 1.3a: Total de dia miercoles " + totalMiercoles + " esperado 47.5");

        verificar("[1.3a] Totales MARTES (39.0) y MIERCOLES (47.5)",
                Math.abs(totalMartes - 39.0) < 1e-9 && Math.abs(totalMiercoles - 47.5) < 1e-9,
                "Martes=" + totalMartes + ", Miercoles=" + totalMiercoles);


        // [1.3b] Total del dia ante dia null o matriz null == 0.0.
        double totalDiaNull = AnalisisCarga.totalDia(cargas, null);
        System.out.println("Prueba 1.3b: Total con dia null " + totalDiaNull + " esperado 0.0");
        double totalMatrizNull = AnalisisCarga.totalDia(null, Dia.LUNES);
        System.out.println("Prueba 13.b: Total con matriz null " + totalMatrizNull + " esperado 0.0");

        verificar("[1.3b] Total 0.0 ante dia null o matriz null",
                Math.abs(totalDiaNull - 0.0) < 1e-9 && Math.abs(totalMatrizNull - 0.0) < 1e-9,
                "diaNull=" + totalDiaNull + ", matrizNull=" + totalMatrizNull);


        // [1.4]  Indice de ruta con mayor carga semanal == 1 (y -1 si null).
        int pruebaRutaMayor = AnalisisCarga.rutaMayorCarga(cargas);
        System.out.println("Prueba 1.4: Ruta con mayor carga semanal " + pruebaRutaMayor + " esperado 1");
        int pruebaRutaNull = AnalisisCarga.rutaMayorCarga(null);
        System.out.println("Prueba 1.4: Ruta null " + pruebaRutaNull + " esperado -1");

        verificar("[1.4] Indice mayor carga == 1 y null == -1",
                pruebaRutaMayor == 1 && pruebaRutaNull == -1,
                "mayor=" + pruebaRutaMayor + ", null=" + pruebaRutaNull);


        // ---------------------------------------------------------------------
        // PARTE 2.A: RUTAREPARTO (OBJETO PARA UNA FILA)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 2. PROBANDO RUTAREPARTO (OBJETO PARA UNA FILA):");

        // Ejemplo de prueba para Parte 2.A:
        // RutaReparto ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]);
        // verificar("[2.1a] Clave y destino en ruta0",
        //           "Ruta-0".equals(ruta0.tuGetterClave()) && "Monterrey".equals(ruta0.tuGetterDestino()), "");

        // POR HACER — Crea ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]) y verifica:
        RutaReparto ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]);

        // [2.1a] Clave == "Ruta-0" y destino == "Monterrey".
        System.out.println("Prueba 2.1a: Clave " + ruta0.getClave() + " esperado Ruta-0");
        System.out.println("Prueba 2.1a: Destino " + ruta0.getDestino() + " esperado Monterrey");

        verificar("[2.1a] Clave Ruta-0 y destino Monterrey",
                "Ruta-0".equals(ruta0.getClave()) && "Monterrey".equals(ruta0.getDestino()),
                "clave=" + ruta0.getClave() + ", destino=" + ruta0.getDestino());


        // [2.1b] Peso de Dia.LUNES == 10.5, Dia.MIERCOLES == 14.5 y null == 0.0.
        System.out.println("Prueba 2.1b: Peso lunes " + ruta0.getPesoDia(Dia.LUNES) + " esperado 10.5");
        System.out.println("Prueba 2.1b: Peso miercoles " + ruta0.getPesoDia(Dia.MIERCOLES) + " esperado: 14.5");
        System.out.println("Prueba 2.1b: Peso null " + ruta0.getPesoDia(null) + " esperado: 0.0");


        double pesoLunes = ruta0.getPesoDia(Dia.LUNES);
        double pesoMiercoles = ruta0.getPesoDia(Dia.MIERCOLES);
        double pesoNull = ruta0.getPesoDia(null);
        verificar("[2.1b] Pesos LUNES (10.5), MIERCOLES (14.5) y null (0.0)",
                Math.abs(pesoLunes - 10.5) < 1e-9
                        && Math.abs(pesoMiercoles - 14.5) < 1e-9
                        && Math.abs(pesoNull - 0.0) < 1e-9,
                "L=" + pesoLunes + ", M=" + pesoMiercoles + ", null=" + pesoNull);


        // [2.2a] Carga total semanal de ruta0 == 62.0.
        System.out.println("Prueba 2.2a: Carga total " + ruta0.cargaTotal() + " esperado 62.0");


        double cargaRuta0 = ruta0.cargaTotal();
        verificar("[2.2a] Carga total semanal de ruta0 == 62.0",
                Math.abs(cargaRuta0 - 62.0) < 1e-9, "obtenido=" + cargaRuta0);


        // [2.2b] Promedio diario de ruta0 == 12.4.
        System.out.println("Prueba 2.2b: Promedio diario " + ruta0.promedioDiario() + " esperado 12.4");


        double promRuta0 = ruta0.promedioDiario();
        verificar("[2.2b] Promedio diario de ruta0 == 12.4",
                Math.abs(promRuta0 - 12.4) < 1e-9, "obtenido=" + promRuta0);


        // [2.3]  toString() de ruta0 contiene "Ruta-0", "Monterrey" y "62.0".
        System.out.println("Prueba 2.3: toString " + ruta0 + " esperado: Ruta-0, destino: Monterrey, total carga: 62.0");


        String textoRuta0 = ruta0.toString();
        verificar("[2.3] toString contiene Ruta-0, Monterrey y 62.0",
                textoRuta0 != null && textoRuta0.contains("Ruta-0")
                        && textoRuta0.contains("Monterrey") && textoRuta0.contains("62.0"),
                "toString=" + textoRuta0);

        // ---------------------------------------------------------------------
        // PARTE 2.B: CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 3. PROBANDO CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS):");
        String[] claves = { "Ruta-0", "Ruta-1", "Ruta-2" };
        String[] destinos = { "Monterrey", "Guadalajara", "Oaxaca" };

        // Ejemplo de prueba para Parte 2.B:
        // CentroDistribucion centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas);
        // verificar("[2.4a] Cantidad == 3 y destino[1] == Guadalajara",
        //           centro.tuCantidad() == 3 && "Guadalajara".equals(centro.tuObtenerRuta(1).tuGetterDestino()), "");

        // POR HACER — Crea centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas) y verifica:
        CentroDistribucion centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas);

        // [2.4a] Cantidad de rutas == 3; obtener la RutaReparto del indice 1 tiene destino "Guadalajara".
        RutaReparto rutaIndice1 = centro.getRuta(1);
        String destinoIndice1 = (rutaIndice1 != null) ? rutaIndice1.getDestino() : null;
        System.out.println("Prueba 2.4a: Cantidad de rutas " + centro.getCantidadRutas() + " esperado 3");
        System.out.println("Prueba 2.4a: Destino en indice 1 " + destinoIndice1 + " esperado Guadalajara");

        verificar("[2.4a] Cantidad == 3 y destino indice 1 == Guadalajara",
                centro.getCantidadRutas() == 3 && "Guadalajara".equals(destinoIndice1),
                "cant=" + centro.getCantidadRutas() + ", dest1=" + destinoIndice1);


        // [2.4b] Obtener la RutaReparto con indice fuera de rango (10 o -1) devuelve null.
        System.out.println("Prueba 2.4b: Indice 10: " + centro.getRuta(10) + " esperado null");
        System.out.println("Prueba 2.4b: Indice -1: " + centro.getRuta(-1) + " esperado null");


        RutaReparto fuera10 = centro.getRuta(10);
        RutaReparto fueraMenos1 = centro.getRuta(-1);
        verificar("[2.4b] Indice fuera de rango (10 y -1) devuelve null",
                fuera10 == null && fueraMenos1 == null,
                "idx10=" + fuera10 + ", idx-1=" + fueraMenos1);


        // [2.5]  Buscar "Ruta-1" devuelve indice 1; buscar "Ruta-9" devuelve -1.
        int indiceRuta1 = centro.buscarPorClave("Ruta-1");
        System.out.println("Prueba 2.5: Buscar Ruta-1: " + indiceRuta1 + " esperado 1");

        int indiceRuta9 = centro.buscarPorClave("Ruta-9");
        System.out.println("Prueba 2.5: Buscar Ruta-9: " + indiceRuta9 + " esperado -1");

        verificar("[2.5] Buscar Ruta-1 == 1 y Ruta-9 == -1",
                indiceRuta1 == 1 && indiceRuta9 == -1,
                "Ruta-1=" + indiceRuta1 + ", Ruta-9=" + indiceRuta9);


        // [2.6a] Total del centro para Dia.MARTES == 39.0 y Dia.MIERCOLES == 47.5.
        System.out.println("Prueba 2.6a: Martes " + centro.totalDia(Dia.MARTES) + " esperado 39.0");
        System.out.println("Prueba 2.6a: Miercoles " + centro.totalDia(Dia.MIERCOLES) + " esperado 47.5");

   
        double centroMartes = centro.totalDia(Dia.MARTES);
        double centroMiercoles = centro.totalDia(Dia.MIERCOLES);
        verificar("[2.6a] Total centro MARTES (39.0) y MIERCOLES (47.5)",
                Math.abs(centroMartes - 39.0) < 1e-9 && Math.abs(centroMiercoles - 47.5) < 1e-9,
                "M=" + centroMartes + ", Mi=" + centroMiercoles);


        // [2.6b] La ruta con mayor carga semanal es el objeto cuya clave es "Ruta-1".
        RutaReparto mayorCarga = centro.rutaMayorCarga();
        String claveMayor = (mayorCarga != null) ? mayorCarga.getClave() : null;
        System.out.println("Prueba 2.6b: Clave con mayor carga " + claveMayor + " esperado Ruta-1");

        verificar("[2.6b] Ruta con mayor carga semanal es Ruta-1",
                "Ruta-1".equals(claveMayor), "obtenido=" + claveMayor);


        // ---------------------------------------------------------------------
        // PARTE 4 (RETO): COPIA Y ORDENAMIENTO POR CARGA SEMANAL
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 4. PROBANDO RETO (COPIA Y ORDENAMIENTO POR CARGA SEMANAL):");

        RutaReparto[] ordenadas = centro.rutasOrdenadasPorCarga();
        // POR HACER:
        // [4.1a] El arreglo devuelto tiene tamano 3 y queda ordenado: Ruta-1, Ruta-0, Ruta-2.
        System.out.println("Prueba 4.1a: Tamanio " + ordenadas.length + " esperado 3");
        for (int i = 0; i < ordenadas.length; i = i + 1) {
        System.out.println("  [" + i + "] " + ordenadas[i].getClave() + " (" + ordenadas[i].cargaTotal() + " kg)");
        }

        boolean ordenadasOk = ordenadas != null && ordenadas.length == 3;
        if (ordenadasOk) {
            for (int i = 0; i < ordenadas.length; i = i + 1) {
                if (ordenadas[i] == null) {
                    ordenadasOk = false;
                }
            }
            if (ordenadasOk) {
                ordenadasOk = "Ruta-1".equals(ordenadas[0].getClave())
                        && "Ruta-0".equals(ordenadas[1].getClave())
                        && "Ruta-2".equals(ordenadas[2].getClave());
            }
        }
        verificar("[4.1a] Ranking sin null y ordenado [Ruta-1, Ruta-0, Ruta-2]",
                ordenadasOk, "tamanio=" + (ordenadas == null ? -1 : ordenadas.length));



        // [4.1b] El arreglo interno del centro conserva su orden original: Ruta-0, Ruta-1, Ruta-2.
        System.out.println("Prueba 4.1b - orden original:");
        for (int i = 0; i < centro.getCantidadRutas(); i = i + 1) {
        RutaReparto actual = centro.getRuta(i);
        System.out.println("  [" + i + "] " + actual.getClave() + " (" + actual.cargaTotal() + " kg)");
        }

        boolean originalOk = centro.getCantidadRutas() == 3
                && "Ruta-0".equals(centro.getRuta(0).getClave())
                && "Ruta-1".equals(centro.getRuta(1).getClave())
                && "Ruta-2".equals(centro.getRuta(2).getClave());
        verificar("[4.1b] Arreglo interno del centro conserva orden [Ruta-0, Ruta-1, Ruta-2]",
                originalOk, "cant=" + centro.getCantidadRutas());



        // Nota:  Aunque aqui se prueba con 3 rutas, tu metodo debe funcionar para cualquier
        //        cantidad de elementos (evita casos fijos con if/else); prueba otros tamanos.

        System.out.println("\n================================================================================");
        System.out.println("  RESUMEN FINAL: " + pruebasExitosas + " de " + totalPruebas + " pruebas exitosas.");
        System.out.println("================================================================================");

        // ---------------------------------------------------------------------
        // PRUEBA PERSONALIZADA (Parte 5.2):
        // Crea un CentroDistribucion con tu primer apellido y al menos 2 rutas propias,
        // imprime su resumen, el total de un dia y las rutas ordenadas por carga.
        // ---------------------------------------------------------------------
        String[] clavesPropias = { "Ruta-Norte", "Ruta-Sur", "Ruta-Oriente" };
        String[] destinosPropios = { "Toluca", "Puebla", "Queretaro" };
        double[][] cargasPropias = {
            { 15.0, 14.0, 16.0, 12.0, 13.0 }, // Total = 70.0
            { 25.0, 22.0, 20.0, 18.0, 15.0 }, // Total = 100.0
            {  8.0, 10.0,  9.0, 11.0,  7.0 }  // Total = 45.0
        };

        CentroDistribucion centroPersonal = new CentroDistribucion("Centro Vidals", clavesPropias, destinosPropios, cargasPropias);

        System.out.println(">>> PRUEBA PERSONALIZADA Centro Vidals:");
        System.out.println("CentroPersonal");
        System.out.println("Total del dia JUEVES: " + centroPersonal.totalDia(Dia.JUEVES) + " kg");

        System.out.println("Rutas ordenadas por carga semanal (mayor a menor):");
        RutaReparto[] ordenPersonal = centroPersonal.rutasOrdenadasPorCarga();
        for (int i = 0; i < ordenPersonal.length; i = i + 1) {
            System.out.println("  " + (i + 1) + ". " + ordenPersonal[i].getClave()
                    + " (" + ordenPersonal[i].getDestino() + ") -> "
                    + ordenPersonal[i].cargaTotal() + " kg");
        }
    }

    /**
     * Registra y reporta en consola el resultado de una verificacion.
     *
     * @param descripcion Que comportamiento se esta evaluando.
     * @param condicion Resultado booleano esperado ({@code true} si pasa la prueba).
     * @param detalle Informacion diagnostica a mostrar solo si falla.
     */
    private static void verificar(String descripcion, boolean condicion, String detalle) {
        totalPruebas++;
        if (condicion) {
            pruebasExitosas++;
            System.out.println("[OK]    " + descripcion);
        } else {
            System.out.println("[FALLO] " + descripcion
                    + (detalle.isEmpty() ? "" : " -> " + detalle));
        }
    }
}

