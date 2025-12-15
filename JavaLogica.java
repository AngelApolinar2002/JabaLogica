import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
        /*
        // EJERCICIO #1
        // Pedir el nombre al usuario
        System.out.print("Ingresa tu nombre: ");
        String nombre = es.nextLine();

        // Mostrar saludo concatenando "Hola" con el nombre
        System.out.println("Hola " + nombre);
         */
        /*
        // ---- EJERCICIO #2 SUMA
        System.out.print("Ingresa el primer número: ");
        int num1 = es.nextInt();
        System.out.print("Ingresa el segundo número: ");
        int num2 = es.nextInt();

        // Calcular la suma
        int suma = num1 + num2;

        // Mostrar el resultado
        System.out.println("La suma de " + num1 + " y " + num2 + " es: " + suma);
         */
        /*
        // --  EJERCICIO #3 -- NUMERO PAR O IMPAR
        // Pedir número al usuario
        System.out.print("Ingresa un número: ");
        int num = es.nextInt();

        // Decisión con condicional
        if (num % 2 == 0) {
            System.out.println("El número " + num + " es PAR.");
        } else {
            System.out.println("El número " + num + " es IMPAR.");
        }
         */
        /*
        // ------ EJERCICIO #4 --  Mayor de dos números
        // Pedir los dos números
        System.out.print("Ingresa el primer número: ");
        int num1 = es.nextInt();

        System.out.print("Ingresa el segundo número: ");
        int num2 = es.nextInt();

        // Comparaciones
        if (num1 > num2) {
            System.out.println("El primer número (" + num1 + ") es mayor que el segundo (" + num2 + ").");
        } else if (num2 > num1) {
            System.out.println("El segundo número (" + num2 + ") es mayor que el primero (" + num1 + ").");
        } else {
            System.out.println("Ambos números son iguales: " + num1);
        }
        */
        /*
        // ------- EJERCICIO #5 --
        // Pedir el número base
        System.out.print("Ingresa un número para mostrar su tabla de multiplicar: ");
        int numero = es.nextInt();

        // Mostrar la tabla del 1 al 10
        System.out.println("Tabla de multiplicar del " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        */
        /*
        // ---- EJERCICIO #6 Contador del 1 al N
        // Pedir el número N
        System.out.print("Ingresa un número N: ");
        int n = es.nextInt();

        // Mostrar la secuencia del 1 al N
        System.out.println("Contando del 1 al " + n + ":");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }

         */
        /*

        // --------------  EJERCICIO #7 --- Suma acumulativa

        // Pedir el número N
        System.out.print("Ingresa un número N: ");
        int n = es.nextInt();
        int suma = 0;

        // Bucle para acumular la suma
        for (int i = 1; i <= n; i++) {
            suma += i;
        }

        // Mostrar resultado
        System.out.println("La suma de los números del 1 al " + n + " es: " + suma);
        */
        /*

        // --------------  Ejercicio 8: Promedio de tres números
        // Pedir los tres números
        System.out.print("Ingresa el primer número: ");
        double num1 = es.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double num2 = es.nextDouble();

        System.out.print("Ingresa el tercer número: ");
        double num3 = es.nextDouble();

        // Calcular el promedio
        double promedio = (num1 + num2 + num3) / 3;

        // Mostrar resultado
        System.out.println("El promedio de " + num1 + ", " + num2 + " y " + num3 + " es: " + promedio);
         */

        /*

        // -------- Ejercicio 9: Calificación aprobatoria
        // Pedir la calificación
        System.out.print("Ingresa tu calificación: ");
        int calificacion = es.nextInt();

        // Comparación
        if (calificacion >= 60) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
         */

        // -----------------  Ejercicio 10: Conversor de temperatura

        // Pedir temperatura en Celsius
        System.out.print("Ingresa la temperatura en grados Celsius: ");
        double celsius = es.nextDouble();

        // Convertir a Fahrenheit
        double fahrenheit = (celsius * 9 / 5) + 32;

        // Mostrar resultado
        System.out.println(celsius + " °C equivalen a " + fahrenheit + " °F");



    }// FIN DEL VOID MAIN

}// FIN DE LA CLASE MAIN