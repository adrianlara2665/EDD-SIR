package es.daw.calculadora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {
    @Test
    public void testSumar() {
        assertEquals(5.0, Calculadora.sumar(2, 3));
    }

    @Test 
    public void testRestar() {
        assertEquals(1.0, Calculadora.restar(3, 2));
    }
    @Test 
    public void testMultiplicar() {
        assertEquals(6.0, Calculadora.multiplicar(3, 2));
    }
    @Test 
    public void testDividir() {
        assertEquals(Double.NaN, Calculadora.dividir(4, 0), 0);
    }
    @Test 
    public void testPotencia() {
        assertEquals(8.0, Calculadora.potencia(2, 3));
    }
    @Test 
    public void testRaiz() {
        assertEquals(3.0, Calculadora.raizCuadrada(9));
    }
    @Test 
    public void testSeno() {
        assertEquals(0.5, Calculadora.seno(30), 0.0001);
    }
    @Test 
    public void testCoseno() {
        assertEquals(0.5, Calculadora.coseno(60), 0.0001);
    }
    @Test 
    public void testCelsiusAFahrenheit() {
        assertEquals(32.0, Calculadora.celsiusAFahrenheit(0));
    }
    @Test 
    public void testFahrenheitACelsius() {
        assertEquals(-17.7778, Calculadora.fahrenheitACelsius(0), 0.0001);
    }
    @Test 
    public void testKilometrosAMillas() {
        assertEquals(6.2, Calculadora.kilometrosAMillas(10), 0.1);
    }
    @Test 
    public void testMillasAKilometros() {
        assertEquals(16.0934, Calculadora.millasAKilometros(10), 0.0001);
    }
    @Test 
    public void testKilogramosALibras() {
        assertEquals(22.0462, Calculadora.kilogramosALibras(10), 0.0001);
    }
    @Test 
    public void testLibrasAKilogramos() {
        assertEquals(4.5359, Calculadora.librasAKilogramos(10), 0.0001);
    }

      @Test
    public void probarDivisionEntreCero() {
        assertTrue(Double.isNaN(
            Calculadora.dividir(4, 0)
        ));
    }

    @Test
    public void probarRaizNegativa() {
        assertTrue(Double.isNaN(
            Calculadora.raizCuadrada(-25)
        ));
    }

    @Test
public void probarMain() {

    java.io.InputStream entradaOriginal = System.in;
    java.io.PrintStream salidaOriginal = System.out;

    java.io.ByteArrayInputStream entrada =
        new java.io.ByteArrayInputStream(
            ("1\n5\n3\n" +
             "2\n5\n3\n" +
             "3\n5\n3\n" +
             "4\n6\n2\n" +
             "5\n2\n3\n" +
             "6\n25\n" +
             "7\n30\n" +
             "8\n60\n" +
             "9\n0\n" +
             "10\n68\n" +
             "11\n10\n" +
             "12\n10\n" +
             "13\n10\n" +
             "14\n10\n" +
             "99\n" +
             "0\n").getBytes()
        );

    java.io.ByteArrayOutputStream salida =
        new java.io.ByteArrayOutputStream();

    try {
        System.setIn(entrada);
        System.setOut(new java.io.PrintStream(salida));

        Calculadora.main(new String[0]);

    } finally {
        System.setIn(entradaOriginal);
        System.setOut(salidaOriginal);
    }

    String resultado = salida.toString();

    assertTrue(resultado.contains("El resultado final es: 8.0"));
    assertTrue(resultado.contains("Gracias por usar la calculadora"));
    
}
@Test
public void probarErrorMenu() {

    java.io.InputStream entradaOriginal = System.in;
    java.io.PrintStream salidaOriginal = System.out;

    java.io.ByteArrayInputStream entrada =
        new java.io.ByteArrayInputStream(
            ("hola\n0\n").getBytes()
        );

    java.io.ByteArrayOutputStream salida =
        new java.io.ByteArrayOutputStream();

    try {
        System.setIn(entrada);
        System.setOut(new java.io.PrintStream(salida));

        Calculadora.main(new String[0]);

    } finally {
        System.setIn(entradaOriginal);
        System.setOut(salidaOriginal);
    }

    String resultado = salida.toString();

    assertTrue(resultado.contains("Error: Entrada no válida"));
    assertTrue(resultado.contains("Gracias por usar la calculadora"));
}

@Test
public void probarConstructor() {
    Calculadora calculadora = new Calculadora();

    assertNotNull(calculadora);
}
}
