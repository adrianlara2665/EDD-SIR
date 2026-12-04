package es.daw.calculadora;

import java.util.Scanner;

public class Calculadora {

    /**
     * Método principal de la calculadora
     * @param args
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 88;
        double primero = 0;
        double segundo = 0;
        double resultado = 0;

        do {
            System.out.println();
            System.out.println("======================================");
            System.out.println("       CALCULADORA SUPER TOTAL");
            System.out.println("======================================");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Potencia");
            System.out.println("6. Raiz cuadrada");
            System.out.println("7. Seno (grados)");
            System.out.println("8. Coseno (grados)");
            System.out.println("9. Celsius a Fahrenheit");
            System.out.println("10. Fahrenheit a Celsius");
            System.out.println("11. Kilometros a millas");
            System.out.println("12. Millas a kilometros");
            System.out.println("13. Kilogramos a libras");
            System.out.println("14. Libras a kilogramos");
            System.out.println("0. Salir");

            try {
                System.out.print("Elige una opción: ");
                opcion = teclado.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.print("Introduce el primer número: ");
                        primero = teclado.nextDouble();
                        System.out.print("Introduce el segundo número: ");
                        segundo = teclado.nextDouble();
                        resultado = sumar(primero, segundo);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 2:
                        System.out.print("Introduce el primer número: ");
                        primero = teclado.nextDouble();
                        System.out.print("Introduce el segundo número: ");
                        segundo = teclado.nextDouble();
                        resultado = restar(primero, segundo);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 3:
                        System.out.print("Introduce el primer número: ");
                        primero = teclado.nextDouble();
                        System.out.print("Introduce el segundo número: ");
                        segundo = teclado.nextDouble();
                        resultado = multiplicar(primero, segundo);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 4:
                        System.out.print("Introduce el primer número: ");
                        primero = teclado.nextDouble();
                        System.out.print("Introduce el segundo número: ");
                        segundo = teclado.nextDouble();
                        resultado = dividir(primero, segundo);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 5:
                        System.out.print("Introduce la base: ");
                        primero = teclado.nextDouble();
                        System.out.print("Introduce el exponente: ");
                        segundo = teclado.nextDouble();
                        resultado = potencia(primero, segundo);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 6:
                        System.out.print("Introduce un número: ");
                        primero = teclado.nextDouble();
                        resultado = raizCuadrada(primero);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 7:
                        System.out.print("Introduce un número: ");
                        primero = teclado.nextDouble();
                        resultado = seno(primero);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 8:
                        System.out.print("Introduce un número: ");
                        primero = teclado.nextDouble();
                        resultado = coseno(primero);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 9:
                        System.out.print("Introduce un número: ");
                        primero = teclado.nextDouble();
                        resultado = celsiusAFahrenheit(primero);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 10:
                        System.out.print("Introduce un número: ");
                        primero = teclado.nextDouble();
                        resultado = fahrenheitACelsius(primero);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 11:
                        System.out.print("Introduce un número: ");
                        primero = teclado.nextDouble();
                        resultado = kilometrosAMillas(primero);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 12:
                        System.out.print("Introduce un número: ");
                        primero = teclado.nextDouble();
                        resultado = millasAKilometros(primero);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 13:
                        System.out.print("Introduce un número: ");
                        primero = teclado.nextDouble();
                        resultado = kilogramosALibras(primero);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 14:
                        System.out.print("Introduce un número: ");
                        primero = teclado.nextDouble();
                        resultado = librasAKilogramos(primero);
                        System.out.println("El resultado final es: " + resultado);
                        break;
                    case 0:
                        System.out.println("Gracias por usar la calculadora");
                        break;
                    default:
                        System.out.println("Opción no válida");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: Entrada no válida. Por favor, introduce un número.");
                teclado.nextLine(); // Limpiar el buffer del scanner
            }

        } while (opcion != 0);
        
        teclado.close();
    }

    /**
     * Método para sumar dos números
     * @param primero Primer número
     * @param segundo Segundo número
     * @return Resultado de la suma
     */
    public static double sumar(double primero, double segundo) {
        return primero + segundo;
    }

    /**
     * Método para restar dos números
     * @param primero Primer número
     * @param segundo Segundo número
     * @return Resultado de la resta
     */
    public static double restar(double primero, double segundo) {
        return primero - segundo;
    }

    /**
     * Método para multiplicar dos números
     * @param primero Primer número
     * @param segundo Segundo número
     * @return Resultado de la multiplicación
     */
    public static double multiplicar(double primero, double segundo) {
        return primero * segundo;
    }

    /**
     * Método para dividir dos números
     * @param primero Primer número
     * @param segundo Segundo número
     * @return Resultado de la división
     */
    public static double dividir(double primero, double segundo) {
        if (segundo == 0) {
            return Double.NaN;
        } else {
            return primero / segundo;
        }
    }

    /**
     * Método para calcular la potencia de un número
     * @param primero Base
     * @param segundo Exponente
     * @return Resultado de la potencia
     */
    public static double potencia(double primero, double segundo) {
        return Math.pow(primero, segundo);
    }

    /**
     * Método para calcular la raíz cuadrada de un número
     * @param primero Número
     * @return Resultado de la raíz cuadrada
     */
    public static double raizCuadrada(double primero) {
        if (primero < 0) {
            return Double.NaN;
        } else {
            return Math.sqrt(primero);
        }
    }

    /**
     * Método para calcular el seno de un número
     * @param primero Número en grados
     * @return Resultado del seno
     */
    public static double seno(double primero) {
        return Math.sin(primero * Math.PI / 180);
    }

    /**
     * Método para calcular el coseno de un número
     * @param primero Número en grados
     * @return Resultado del coseno
     */
    public static double coseno(double primero) {
        return Math.cos(primero * Math.PI / 180);
    }

    /**
     * Método para convertir grados Celsius a grados Fahrenheit
     * @param primero Temperatura en Celsius
     * @return Temperatura en Fahrenheit
     */
    public static double celsiusAFahrenheit(double primero) {
        return primero * 1.8 + 32;
    }

    /**
     * Método para convertir grados Fahrenheit a grados Celsius
     * @param primero Temperatura en Fahrenheit
     * @return Temperatura en Celsius
     */
    public static double fahrenheitACelsius(double primero) {
        return (primero - 32) / 1.8;
    }

    /**
     * Método para convertir kilómetros a millas
     * @param primero Distancia en kilómetros
     * @return Distancia en millas
     */
    public static double kilometrosAMillas(double primero) {
        return primero * 0.621371;
    }

    /**
     * Método para convertir millas a kilómetros
     * @param primero Distancia en millas
     * @return Distancia en kilómetros
     */
    public static double millasAKilometros(double primero) {
        return primero * 1.609344;
    }

    /**
     * Método para convertir kilogramos a libras
     * @param primero Peso en kilogramos
     * @return Peso en libras
     */
    public static double kilogramosALibras(double primero) {
        return primero * 2.20462262;
    }

    /**
     * Método para convertir libras a kilogramos
     * @param primero Peso en libras
     * @return Peso en kilogramos
     */
    public static double librasAKilogramos(double primero) {
        return primero / 2.20462262;
    }
}
