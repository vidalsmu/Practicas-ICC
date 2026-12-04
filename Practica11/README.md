# Práctica 11: Arreglos de Objetos, Matrices y Datos por Consola (`CentroDistribucion`)
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Descripción de la práctica

El diseño se divide en AnalisisCarga para calculos sobre matrices y días, RutaReparto para representar cada ruta individual con su carga y promedio, CentroDistribucion para agrupar rutas, calcular totales, buscar y ordenar sobre una copia sin alterar el arreglo original, ReporteCentro para ejecutar reportes desde consola y PruebaDistribucion para las pruebas. 
En las pruebas se validaron promedios, totales por día, búsquedas, casos null o vacíos, el ordenamiento y la conservación del orden inicial.
Al final hay una prueba personalizada que muestra resumen, total de un día y rutas ordenadas.
>

---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta:

### 1. Compilación
```bash
javac -d bin src/*.java
```

### 2. Ejecución de pruebas (`PruebaDistribucion`) y programa por consola (`ReporteCentro`)
```bash
java -cp bin PruebaDistribucion
java -cp bin ReporteCentro
java -cp bin ReporteCentro Norte 12.0 15.5 14.0 18.5 15.0
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber creado los comentarios Javadoc con `@param` y `@return` de todos los constructores y métodos que implementaste antes de ejecutar el comando.)*
```bash
javadoc -d doc -author -version src /*.java
```

---

## Evidencia de ejecución

Copia y pega aquí la salida completa de `PruebaDistribucion` (incluyendo tus verificaciones en `[OK]` y tu prueba personalizada) y las ejecuciones de `ReporteCentro` (sin argumentos suficientes, con `Norte` y con `Centro Sur`):

```text
  RESUMEN FINAL: 18 de 18 pruebas exitosas.

```

---

## Preguntas de reflexión

1. **En la Parte 1 (`AnalisisCarga`), el cálculo de promedios por ruta pudo apoyarse directamente en un método diseñado para arreglos unidimensionales (`double[]`), mientras que la suma de un día específico necesitó un ciclo explícito recorriendo ruta por ruta. Explica por qué ocurre esta diferencia según la forma en que Java representa una matriz (`double[][]`).**
   > Una matriz double[][] es un arreglo donde cada fila ya es un arreglo double[] (Un arreglo de arreglos).
   Por eso el promedio de una ruta se puede pasar directo a un metodo de un solo arreglo, mientras que para sumar un día se tiene que recorrer fila por fila para tomar el mismo día de cada ruta

2. **En la Parte 2.5 (`CentroDistribucion`), ¿tu implementación considera `"Ruta-0"` como algo diferente a `"ruta-0"`? Justifica qué ocurre con tu código en ese caso y qué pasaría si compararas cadenas usando `==` en lugar del método adecuado de `String`.**
   > Como use .equals "Ruta-0" y "ruta-0" son distintos porque distingue mayusculas y minusculas, si la ruta guardada es "Ruta-0" y busca "ruta-0" va a devolver -1.
   Usar == estaría mal para comparar texto porque revisa si son la misma referencia en memoria y no si tienen los mismos caracteres puede dar false aunque el texto sea igual.

3. **Al ejecutar `ReporteCentro` desde la terminal con los datos de `Norte` y de `Centro Sur`, ¿qué efecto tiene escribir comillas alrededor de `"Centro Sur"` sobre el arreglo `String[] args` que recibe `main`, y por qué en `ReporteCentro` basta revisar `args.length` sin necesidad de verificar `args == null`?**
   > Las comillas hacen que "Centro Sur" quede en una sola posición de args en vez de en dos por el espacio. 
   En main Java siempre crea el arreglo args (si no se pasan argumentos queda vacío con args.length == 0) así que nunca llega como null y basta con revisar args.length.

4. **En `RutaReparto` y `CentroDistribucion` cada objeto guarda su propia información en atributos, pero ¿consideraste necesario definir atributos o crear instancias con `new` para usar `AnalisisCarga`? Explica cómo decidiste diseñar e invocar sus métodos y por qué.**
   > No necesita guardar datos ni crear objetos porque cada metodo recibe la información y devuelve el calculo directo. 
   Por eso se llaman como métodos static desde AnalisisCarga sin hacer new AnalisisCarga().

---

## Comentarios adicionales sobre tu experiencia

Agrega aquí cualquier observación pertinente sobre el desarrollo de la práctica (por ejemplo: qué decisiones tomaste al diseñar tus métodos, qué partes te costaron más trabajo o dónde te atoraste).
> Me atoré bastante para el total de pruebas [OK] y [FALLO], creo que lo que más me costó fue el algoritmo de ordenamiento pero me base en el que esta en la presentación.
Me agradó que ahora nosotros tengamos que diseñar las pruebas, aunque al inicio sentí que era más trabajo, después me ayudo a entender mejor lo que estaba haciendo.
