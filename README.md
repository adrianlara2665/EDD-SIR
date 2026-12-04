# Calculadora de terminal

Calculadora escrita en Java que funciona desde la terminal. Permite realizar operaciones aritméticas, trigonométricas y conversiones de unidades mediante un menú interactivo.

El proyecto utiliza Maven para compilar el código y ejecutar las pruebas con JUnit 5.

## Índice

- [Funcionamiento general](#funcionamiento-general)
- [Operaciones disponibles](#operaciones-disponibles)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Requisitos](#requisitos)
- [Cómo ejecutar la aplicación](#cómo-ejecutar-la-aplicación)
- [Pruebas automatizadas](#pruebas-automatizadas)
- [Explicación paso a paso de cada prueba](#explicación-paso-a-paso-de-cada-prueba)
- [Casos especiales](#casos-especiales)

## Funcionamiento general

La aplicación comienza en el método `main` de la clase `Calculadora`. Primero crea un objeto `Scanner` que lee lo que el usuario escribe por teclado.

Después muestra un menú dentro de un bucle `do-while`:

1. Se muestran las opciones disponibles.
2. Se lee la opción introducida.
3. Se solicitan los datos necesarios.
4. Se llama al método correspondiente.
5. Se muestra el resultado.
6. El proceso se repite hasta que se introduce `0`.

Las entradas incorrectas se controlan mediante un bloque `try-catch`. Si se introduce texto cuando se esperaba un número, se muestra un mensaje de error y se limpia el contenido pendiente del `Scanner`.

## Operaciones disponibles

| Opción | Operación | Fórmula o método |
|---|---|---|
| 1 | Sumar | `primero + segundo` |
| 2 | Restar | `primero - segundo` |
| 3 | Multiplicar | `primero * segundo` |
| 4 | Dividir | `primero / segundo` |
| 5 | Potencia | `Math.pow(primero, segundo)` |
| 6 | Raíz cuadrada | `Math.sqrt(primero)` |
| 7 | Seno | `Math.sin(grados * PI / 180)` |
| 8 | Coseno | `Math.cos(grados * PI / 180)` |
| 9 | Celsius a Fahrenheit | `celsius * 1.8 + 32` |
| 10 | Fahrenheit a Celsius | `(fahrenheit - 32) / 1.8` |
| 11 | Kilómetros a millas | `kilometros * 0.621371` |
| 12 | Millas a kilómetros | `millas * 1.609344` |
| 13 | Kilogramos a libras | `kilogramos * 2.20462262` |
| 14 | Libras a kilogramos | `libras / 2.20462262` |
| 0 | Salir | Finaliza el bucle |

La entrada y salida utilizan valores `double`, por lo que las operaciones admiten números decimales.

## Estructura del proyecto

```text
EDD-SIR/
|-- pom.xml
|-- README.md
`-- src/
    |-- main/
    |   `-- java/
    |       `-- es/daw/calculadora/
    |           `-- Calculadora.java
    `-- test/
        `-- java/
            `-- es/daw/calculadora/
                `-- CalculadoraTest.java
```

- `Calculadora.java` contiene el menú y las operaciones matemáticas.
- `CalculadoraTest.java` contiene las pruebas unitarias y las pruebas del menú.
- `pom.xml` define el proyecto, Java, JUnit y los plugins de Maven.

## Requisitos

Necesitas tener instalado:

- Java compatible con la configuración de Maven.
- Maven.

El proyecto está configurado en `pom.xml` con una versión de compilación de Java y JUnit. Desde la raíz del proyecto, puedes comprobar las herramientas disponibles con:

```powershell
java -version
mvn -version
```

## Cómo ejecutar la aplicación

Desde la carpeta raíz del proyecto, compila y ejecuta el JAR con Maven:

```powershell
mvn clean package
java -jar target\calculadora-terminal-1.0-SNAPSHOT.jar
```

Al iniciar aparecerá el menú. Por ejemplo:

```text
1. Sumar
...
0. Salir
Elige una opción: 1
Introduce el primer número: 5
Introduce el segundo número: 3
El resultado final es: 8.0
```

Para terminar, introduce `0`.

También puedes compilar y ejecutar desde tu IDE usando la clase `es.daw.calculadora.Calculadora` y el método `main`.

## Pruebas automatizadas

Las pruebas están escritas con JUnit Jupiter y se encuentran en `CalculadoraTest.java`.

Para ejecutar todas las pruebas:

```powershell
mvn test
```

JUnit detecta automáticamente los métodos marcados con `@Test`. Maven devuelve una salida indicando cuántas pruebas han pasado o si alguna ha fallado.

Una prueba correcta tiene normalmente tres partes:

1. Preparar los datos de entrada.
2. Ejecutar el método que se quiere probar.
3. Comprobar el resultado con un método `assert`.

### Métodos de comprobación utilizados

- `assertEquals(valorEsperado, valorReal)`: comprueba que ambos valores sean iguales.
- `assertEquals(valorEsperado, valorReal, tolerancia)`: admite una pequeña diferencia en valores decimales.
- `assertTrue(condicion)`: comprueba que una condición sea verdadera.
- `assertNotNull(objeto)`: comprueba que el objeto no sea `null`.
- `Double.isNaN(valor)`: comprueba si el resultado no es un número válido.

La tolerancia evita que pequeñas diferencias de precisión hagan fallar una operación decimal.

## Explicación paso a paso de cada prueba

### Pruebas de operaciones aritméticas

#### `testSumar`

1. Se llaman al método `sumar` con `2` y `3`.
2. El método devuelve `2 + 3`.
3. `assertEquals(5.0, resultado)` confirma que el resultado sea `5.0`.

#### `testRestar`

1. Se pasan `3` y `2` al método `restar`.
2. Se calcula `3 - 2`, cuyo resultado es `1`.
3. La prueba espera `1.0`.

#### `testMultiplicar`

1. Se llama a `multiplicar(3, 2)`.
2. Se obtiene `3 * 2 = 6`.
3. `assertEquals` verifica que el resultado sea `6.0`.

#### `testDividir`

1. Se pasa `4` como dividendo y `0` como divisor.
2. El método reconoce el divisor cero y devuelve `Double.NaN`.
3. La prueba compara el resultado con `Double.NaN`.
4. El valor `0` es la tolerancia decimal indicada en esta comprobación.

También existe una segunda comprobación más explícita con `probarDivisionEntreCero`, que utiliza `Double.isNaN`.

#### `testPotencia`

1. Se llama a `potencia(2, 3)`.
2. Java calcula `2` elevado a `3`.
3. La prueba espera `8.0`.

### Pruebas de raíz y trigonometría

#### `testRaiz`

1. Se pasa `9` al método `raizCuadrada`.
2. `Math.sqrt(9)` devuelve `3`.
3. La prueba espera `3.0`.

#### `probarRaizNegativa`

1. Se pasa `-25` a `raizCuadrada`.
2. El método detecta que el número es negativo.
3. Devuelve `Double.NaN`.
4. `assertTrue(Double.isNaN(...))` comprueba que el resultado no sea un número.

#### `testSeno`

1. Se pasa `30` grados al método `seno`.
2. El método convierte los grados a radianes.
3. `Math.sin(...)` produce aproximadamente `0.5`.
4. La tolerancia `0.0001` permite pequeñas diferencias decimales.

#### `testCoseno`

1. Se pasa `60` grados al método `coseno`.
2. Los grados se convierten a radianes.
3. `Math.cos(...)` produce aproximadamente `0.5`.
4. La tolerancia `0.0001` acepta variaciones mínimas.

### Pruebas de conversiones de temperatura

#### `testCelsiusAFahrenheit`

1. Se pasa `0` grados Celsius.
2. El método calcula `0 * 1.8 + 32`.
3. El resultado esperado es `32.0`.

#### `testFahrenheitACelsius`

1. Se pasa `0` grados Fahrenheit.
2. El método calcula `(0 - 32) / 1.8`.
3. El resultado es aproximadamente `-17.7778`.
4. La tolerancia `0.0001` permite diferencias mínimas del cálculo.

### Pruebas de conversiones de longitud y peso

#### `testKilometrosAMillas`

1. Se pasan `10` kilómetros.
2. El método multiplica por `0.621371`.
3. La prueba espera aproximadamente `6.2`.
4. La tolerancia `0.1` permite el redondeo.

#### `testMillasAKilometros`

1. Se pasan `10` millas.
2. Se multiplican por `1.609344`.
3. El resultado esperado es aproximadamente `16.0934`, con una tolerancia de `0.0001`.

#### `testKilogramosALibras`

1. Se pasan `10` kilogramos.
2. Se multiplican por `2.20462262`.
3. El resultado esperado es aproximadamente `22.0462`, con una tolerancia de `0.0001`.

#### `testLibrasAKilogramos`

1. Se pasan `10` libras.
2. Se divide entre `2.20462262`.
3. El resultado esperado es aproximadamente `4.5359`, con una tolerancia de `0.0001`.

### Pruebas de entrada y salida del menú

Las pruebas `probarMain` y `probarErrorMenu` no prueban directamente un único cálculo. Sustituyen la entrada y salida estándar del sistema para simular a un usuario desde JUnit.

#### `probarMain`

1. Se guarda `System.in`, que representa el teclado real.
2. Se guarda `System.out`, que representa la consola real.
3. Se crea un `ByteArrayInputStream` con una secuencia de opciones y números.
4. Se crea un `ByteArrayOutputStream` para guardar temporalmente los textos que escribe el programa.
5. `System.setIn(...)` hace que `Scanner` lea la entrada simulada.
6. `System.setOut(...)` hace que las impresiones se escriban en la salida simulada.
7. Se ejecuta `Calculadora.main(new String[0])`.
8. El bloque `finally` restaura la entrada y salida originales, incluso si aparece un error.
9. Se convierte la salida capturada en texto.
10. Se comprueba que aparezca `El resultado final es: 8.0`.
11. Se comprueba que aparezca el mensaje `Gracias por usar la calculadora`.

La entrada simulada recorre todas las opciones del menú y termina con `0`.

#### `probarErrorMenu`

1. Se sustituyen la entrada y la salida estándar.
2. Se introduce `hola`, un texto que no puede convertirse a entero.
3. El `Scanner` lanza una excepción al leer la opción.
4. El bloque `catch` muestra `Error: Entrada no válida`.
5. A continuación se introduce `0` para salir del menú.
6. La prueba comprueba que aparecen los mensajes de error y despedida.
7. Finalmente se restauran `System.in` y `System.out`.

#### `probarConstructor`

1. Se crea una instancia con `new Calculadora()`.
2. `assertNotNull` comprueba que el objeto existe.
3. Esta prueba no modifica datos ni ejecuta operaciones.

Aunque la clase contiene principalmente métodos estáticos y `main`, Java permite igualmente crear una instancia.

## Casos especiales

### División entre cero

Si el segundo número es `0`, el método `dividir` devuelve `Double.NaN`.

```java
Calculadora.dividir(4, 0); // Double.NaN
```

`NaN` significa “Not a Number” y representa un resultado matemático no válido.

### Raíz cuadrada negativa

Si se solicita la raíz de un número menor que cero, `raizCuadrada` devuelve `Double.NaN`.

```java
Calculadora.raizCuadrada(-25); // Double.NaN
```

### Entrada no válida

Si el usuario introduce texto en lugar de un número, el método `main` captura la excepción y muestra:

```text
Error: Entrada no válida. Por favor, introduce un número.
```

Después limpia el `Scanner` y vuelve a mostrar el menú.

### Documentación (Javadoc)

Para generar la documentación en la carpeta `docs`:

```bash
javadoc -d docs -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 src\main\java\es\daw\calculadora\Calculadora.java
```