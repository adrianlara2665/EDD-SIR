package es.daw.calculadora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {
    @Test
    public void testSumar() {
        assertEquals(5.0, Calculadora.calcular(1, 2, 3));
    }

    @Test 
    public void testRestar() {
        assertEquals(1.0, Calculadora.calcular(2, 3, 2));
    }
    @Test 
    public void testMultiplicar() {
        assertEquals(6.0, Calculadora.calcular(3, 2, 3));
    }
    @Test 
    public void testDividir() {
        assertEquals(Double.NaN, Calculadora.calcular(3, 2, 0), 0.0);
    }
    @Test 
    public void testPotencia() {
        assertEquals(8.0, Calculadora.calcular(5, 2, 3));
    }
    @Test 
    public void testRaiz() {
        assertEquals(3.0, Calculadora.calcular(6, 9, 9));
    }
    @Test 
    public void testSeno() {
        assertEquals(0.5, Calculadora.calcular(7, 30, 0), 0.0001);
    }
    @Test 
    public void testCoseno() {
        assertEquals(0.5, Calculadora.calcular(8, 60, 0), 0.0001);
    }
    @Test 
    public void testCelsiusAFahrenheit() {
        assertEquals(32.0, Calculadora.calcular(9, 0, 0));
    }
    @Test 
    public void testFahrenheitACelsius() {
        assertEquals(-17.7778, Calculadora.calcular(10, 0, 0), 0.0001);
    }
    @Test 
    public void testKilometrosAMillas() {
        assertEquals(6.2, Calculadora.calcular(11, 10, 0), 0.0001);
    }
    @Test 
    public void testMillasAKilometros() {
        assertEquals(16.0934, Calculadora.calcular(12, 10, 0), 0.0001);
    }
    @Test 
    public void testKilogramosALibras() {
        assertEquals(22.0462, Calculadora.calcular(13, 10, 0), 0.0001);
    }
    @Test 
    public void testLibrasAKilogramos() {
        assertEquals(4.5359, Calculadora.calcular(14, 10, 0), 0.0001);
    }

}
