# Práctica 12: Herencia, Polimorfismo, Clases Abstractas e Interfaces
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos de entrega

- **Nombre completo:** Vidals Muñoz Ximena Guadalupe
- **Número de cuenta:** 324207785
- **Correo institucional:** vidals@ciencias.unam.mx
---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta (`practica12/`):

### 1. Compilación
```bash
javac -d bin src/*.java
```

### 2. Ejecución de pruebas (`PruebaMensajeria`)
```bash
java -cp bin PruebaMensajeria
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber agregado comentarios Javadoc con `@param`, `@return` y `@author` antes de ejecutar el comando.)*
```bash
javadoc -d doc -author -version src/*.java
```

---

## Evidencia de ejecución

Pega aquí la salida completa de `PruebaMensajeria` en terminal mostrando todas las verificaciones en `[OK]`:

================================================================================
  ICC 2027-1 | VERIFICACION DE PRUEBAS: MENSAJERIA Y FLOTA (PRACTICA 12)

>>> 1.A PROBANDO CLASE BASE ENVIO:
[OK]    [1.1a] Normalizacion de pesoKg (1.0) y tarifaBase (0.0)
[OK]    [1.2a] Costo base tras normalizar == 12.0
[OK]    [1.2b] Costo base normal (2.5 kg, $30.0) == 60.0
[OK]    [1.1b] Estado inicial pendiente (entregado == false)
[OK]    [1.1c] Primera llamada a marcarEntregado() devuelve true
[OK]    [1.1d] Segunda llamada consecutiva a marcarEntregado() devuelve false
[OK]    [1.1e] toString() incluye el codigo ENV-01

>>> 1.B PROBANDO SUBCLASE ENVIOORDINARIO:
[OK]    [1.3a] Entrega en sucursal aplica 15% de descuento (85.0)
[OK]    [1.3b] diasEstimados <= 0 se ajusta a 1
[OK]    [1.3c] Entrega a domicilio conserva costo completo (100.0)
[OK]    [1.3d] toString() antepone [Ordinario]

>>> 1.C PROBANDO SUBCLASE ENVIOEXPRESS:
[OK]    [1.4a] Express sin seguro (5 kg, tarifa 40) == 150.0
[OK]    [1.4b] Paquete de 5 kg permite activar seguro (180.0)
[OK]    [1.4c] Seguro puede desactivarse regresando a 150.0
[OK]    [1.4d] Paquete > 25 kg rechaza seguro (false) y conserva costo 450.0
[OK]    [1.4e] toString() antepone [Express]

>>> 2. PROBANDO CENTROMENSAJERIA (POLIMORFISMO POR HERENCIA):
[OK]    [2.1] Total inicial del corte (ignorando null) == 685.0
[OK]    [2.2a] asegurarExpressPendientes() solo logra asegurar 1 envio (x1)
[OK]    [2.2b] Nuevo total del corte tras asegurar x1 == 715.0
[OK]    [2.2c] EnvioExpress ya entregado no se asegura automaticamente (0)

>>> 3. PROBANDO CLASE ABSTRACTA UNIDADREPARTO Y FLOTA:
[OK]    [3.1a] CamionetaReparto 20.0 km == 200.0 y km <= 0 == 0.0
[OK]    [3.1b] MotoReparto valida cilindrada minima (>= 50 -> 125)
[OK]    [3.1c] MotoReparto 10.0 km == 35.0 y 20.0 km (con bono) == 95.0
[OK]    [3.2] Gasto total de flota en 20.0 km (ignorando null) == 295.0

>>> 4.1 PROBANDO INTERFAZ IMPRIMIBLE EN CENTROMENSAJERIA:
Sucursal: Sucursal Norte
[FICHA ENVIO] Codigo: ORD-01 | Peso: 5.0 kg | Entregado: No
[FICHA ENVIO] Codigo: EXP-01 | Peso: 5.0 kg | Entregado: No
[FICHA UNIDAD] Camioneta null | Conductor: null
[FICHA UNIDAD] Moto MOT-03 | Conductor: Ana Ruiz
[OK]    [4.1a] imprimirFichas() imprime y cuenta los 4 elementos no nulos
[OK]    [4.1b] Fichas generadas por Envio y MotoReparto son validas

>>> PRUEBAS PROPIAS (1.5 EnvioInternacional, 2.2 y 4.2 Asegurable):
[OK]    [1.5a] Costo de EnvioInternacional incluye cargo de aduana (194.0)
[OK]    [1.5b] Pais vacio y cargo negativo queda en 0.0
[OK]    [2.2d] asegurarExpressPendientes() ignora EnvioInternacional y asegura xElegible
[OK]    [4.2a] EnvioExpress con seguro == 5000.0
[OK]    [4.2b] CamionetaReparto == 120000.0
[OK]    [4.2c] EnvioInternacional == 10% del costo

================================================================================
  RESUMEN FINAL: 32 de 32 pruebas exitosas.


---

## Consideraciones de diseño y análisis de pruebas

### Parte 1.2 (`Envio` --- `probarEnvio`)
- **a)** ¿En qué línea(s) de `probarEnvio()` se invoca por segunda vez `marcarEntregado()` sobre un mismo envío?
  > En probarEnvio, primero se guarda boolean primeraEntrega = env1.marcarEntregado() linea 66 y en la línea siguiente se hace la segunda llamada sobre env1 que es boolean segundaEntrega = env1.marcarEntregado() en la linea 67;

- **b)** ¿Por qué debe verificarse que esa segunda llamada devuelva `false`?
  > Porque marcar un envío como entregado solo debe ser la primera vez que registra su entrega y nada deebería alterar eso

### Parte 1.3 (`EnvioOrdinario` --- `probarEnvioOrdinario`)
Un compañero propone evitar la llamada a `super` escribiendo `return getTarifaBase() * 0.85;` cuando se entregue en sucursal:
- **a)** ¿Qué valor exacto devolvería esa propuesta para `e1` en lugar de `85.0`?
  > Devolvería 34.0 ya que e1 tiene tarifaBase = 40.0, y 40.0 por 0.85 es igual a 34.0.

- **b)** ¿En qué línea(s) de `probarEnvioOrdinario()` se detectaría el fallo?
  > En la verificación 1.3a Entrega en sucursal aplica 15% de descuento (85.0), donde se comprueba Math.abs(e1.calcularCosto() - 85.0) < 1e-9.

- **c)** Considerando las validaciones de `Envio`, ¿podría existir algún envío válido donde esa fórmula errónea coincida con el costo real? Justifica brevemente.
  > No porque Envio siempre da un peso mínimo de 1.0 y cobra 12.0 por cada kilogramo, entonces siempre hay un cargo por peso mayor a cero.

### Parte 1.4 (`EnvioExpress` --- `probarEnvioExpress`)
- **a)** ¿En qué línea(s) de `probarEnvioExpress()` se intenta asegurar el paquete que rebasa los `25.0 kg`?
  > En la linea 123, primero se crea el paquete x2 con 30.0 kg y abajo se llama a x2.activarSeguroFragil(true)

- **b)** ¿Por qué conviene verificar tanto el retorno booleano de `activarSeguroFragil(true)` como que `calcularCosto()` permanezca sin cargo extra?
  > Para asegurarte de que funcione bien por partida doble, que el método si rechace el seguro devolviendo false y que el costo no suba por error cobrando  $30 cuando no corresponde.

### Parte 1.5 (`EnvioInternacional` --- Consideraciones de diseño)
Explica tus decisiones para modelar los paquetes internacionales: ¿utilizaste herencia (y respecto a qué clase) o no, y por qué?, ¿qué datos adicionales incluiste y qué reglas particulares definiste para considerar válido el estado de un objeto?
> Use herencia extendiendo de Envio porque un envío internacional sigue siendo un envío con código, peso, tarifa base y estado de entrega
Le agregué paisDestino y cargoAduana para mostrar el destino y el costo al mandarlo lejos
Como reglas de validez, si paisDestino viene nulo o vacío lo guardo como "No especifico pais de envio" y si cargoAduana es menor que 0 lo ajusto a 0.0 

### Parte 2.2 (`CentroMensajeria` --- `probarCentroMensajeria`)
Supón que en `asegurarExpressPendientes()` alguien convierte directamente cada elemento no nulo con `(EnvioExpress) envios[i]` sin verificar antes su tipo:
- **a)** ¿Ese cambio provocaría un error de compilación o de ejecución al correr `probarCentroMensajeria()`?
  > Provocaria un error de ejecución (ClassCastException), sí compila pero al correr truena cuando intenta convertir un envío que no es EnvioExpress

- **b)** ¿En qué elemento del arreglo de prueba fallaría?
  > En el primero e1 porque es un EnvioOrdinario y no un EnvioExpress

- **c)** ¿Por qué en `calcularTotalEnvios()` no se necesita usar `instanceof` ni hacer una conversión (*cast*)?
  > Porque todos los envíos heredan calcularCosto() de Envio y cada tipo ya tiene su propia versión y Java elige la correcta

### Parte 3.3 (`UnidadReparto` --- Experimento de error con clase abstracta)
- **a)** ¿Por qué conviene declarar `UnidadReparto` como `abstract` y qué implicaría en el dominio si se dejara como una clase concreta?
  > Porque una unidad de reparto generica no tiene una regla propia para calcular el costo de ruta y no tiene sentido registrar una unidad sin saber de que tipo de vehículo es
  Si se dejara como clase concreta se podrían crear objetos de UnidadReparto genéricos o sin un cálculo de ruta definido

- **b)** Reporte del experimento intentando crear directamente `new UnidadReparto(...)` en `PruebaMensajeria.java` *(recuerda dejar comentada la instrucción en el código antes de entregar)*:
  - **Tipo de error:** Error de compilacion 
  - **Código propuesto:**
    ```java
    UnidadReparto uGenerica = new UnidadReparto("UNI-01", "Ana");
    ```
  - **Mensaje mostrado en consola:**
    ```text
    src/PruebaMensajeria.java:198: error: UnidadReparto is abstract; cannot be instantiated
        UnidadReparto uGenerica = new UnidadReparto("UNI-01", "Ana");
                                  ^
1 error

    ```

### Parte 4.1 (`Imprimible` --- `probarImprimibles`)
- **a)** ¿Qué tipos de objetos del sistema se pueden agregar en un arreglo de tipo `Imprimible[]`?
  > Cualquier clase que implemente Imprimible: envíos (Envio, EnvioOrdinario, EnvioExpress, EnvioInternacional) y unidades de reparto (CamionetaReparto, MotoReparto), tambien valores null

- **b)** ¿En qué método y línea(s) de `PruebaMensajeria.java` se prueba esto?
  > En el método, probarImprimibles() donde se crea el arreglo Imprimible[] elementos = { e1, x1, null, cam, moto } en la línea 213 y se llama a centro.imprimirFichas(elementos) en la linea 215

- **c)** Si dentro de `imprimirFichas(Imprimible[] elementos)` alguien escribiera `elementos[i].calcularCosto()` argumentando que en el arreglo hay envíos, ¿qué ocurriría al compilar y por qué?
  > Error de compilación, porque los elementos se tratan como Imprimible y esa interfaz solo tiene generarFicha(), no calcularCosto().

---

## Comentarios adicionales

Agrega aquí cualquier observación sobre el desarrollo de la práctica (decisiones de diseño en `EnvioInternacional` o `Asegurable`, dificultades encontradas, etc.).
> La practica estuvo muy bien, un poco larga pero me agrada que siempre usemos lo que ya aprendimos, me parece increible que con herencia podamos ahorrarnos por asi decir codigo, las pruebas de PruebaMensajeria que ya vienen me ayudan demasiado para saber si lo estoy haciendo bien y tambien para guiarme y hacer las mias propias :)
En cuanto a las decisiones de diseño
En Asegurable primero defini calcularMontoCobertura() para calcular la cobertura de distintos elementos mediante Asegurable[], y para EnvioInternacional primero agregue el pais de destino y luego el cargo por aduana, lo demas fue para comprobar que no fueran nulos o negativos y al final imprimir la informacion, tambien en caso de que fuera asegurable decidí que se le aumentara 10% al costo base