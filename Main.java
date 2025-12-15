import java.util.Scanner;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner es = new Scanner(System.in);
/*
        //------------------------------- EJERCICO #1
        //
        System.out.print("Ingresa Tu nombre: ");
        String nombre = es.nextLine();

        System.out.print("Ingresa tu edad: ");
        int edad = es.nextInt();


        int anio = 2025-edad;
        // Imprime el mensaje
        System.out.println("\nHola, " + nombre + ". Tienes " + edad +
                " años. ¡Bienvenido a Java!, naciste en el año " + anio);

*/
        /*

        // ------------------------ EJERCICIO # 2 -- positivo - negativo

        System.out.print("Ingrese el primer número: ");
        int num1 = es.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int num2 = es.nextInt();

        // Menú de operaciones
        System.out.println("\nSeleccione la operación: 1.Suma 2.Resta 3.Multiplicacion 4. Division");
        int opcion = es.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("La suma es: " + (num1 + num2));
                break;
            case 2:
                System.out.println("La resta es: " + (num1 - num2));
                break;
            case 3:
                System.out.println("La multiplicación es: " + (num1 * num2));
                break;
            case 4:
                if (num2 != 0) {
                    System.out.println("La división es: " + ((double) num1 / num2));
                } else {
                    System.out.println("Error: No se puede dividir entre 0.");
                }
                break;
            default:
                System.out.println("Opción no válida.");
        } // FIN DE SWITCH


         */
        /*


        // ------------------------------- EJERCICIO #3  -- PAR
        // Solicitar número al usuario
        System.out.print("Ingresa un número entero: ");
        int numero = es.nextInt();

        // Verificar si es par o impar
        if (numero % 2 == 0) {
            System.out.println("El número " + numero + " es PAR.");
        } else {
            System.out.println("El número " + numero + " es IMPAR.");
        }

        // Verificar si es positivo, negativo o cero
        if (numero > 0) {
            System.out.println("El número es POSITIVO.");
        } else if (numero < 0) {
            System.out.println("El número es NEGATIVO.");
        } else {
            System.out.println("El número es CERO.");
        }

         */

        /*

        //-------------  EJERCICIO #4
        // MAYOR DE TRES NUMEROS

        // Pedir los tres números
        System.out.print("Ingresa el primer número: ");
        int num1 = es.nextInt();

        System.out.print("Ingresa el segundo número: ");
        int num2 = es.nextInt();

        System.out.print("Ingresa el tercer número: ");
        int num3 = es.nextInt();

        // Determinar el mayor con condicionales anidados
        int mayor;
        if (num1 >= num2 && num1 >= num3) {
            mayor = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            mayor = num2;
        } else {
            mayor = num3;
        }

        System.out.println("El número mayor es: " + mayor);

        // verificar si hay números iguales
        if (num1 == num2 || num1 == num3 || num2 == num3) {
            System.out.println("Hay números iguales entre los ingresados.");
        } else {
            System.out.println("Todos los números son diferentes.");
        }

         */
        /*




        //-------------  EJERCICIO #5
        // Pedir el número N
        System.out.print("Ingresa un número N: ");
        int n = es.nextInt();

        int suma = 0;

        // Bucle for para contar del 1 al N
        System.out.println("Los números del 1 al " + n + " son:");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
            suma += i; // acumulamos la suma
        }

        // Mostrar la suma total
        System.out.println("\nLa suma total de los números es: " + suma);

         */

        /*

        // ---------------------- EJERCICIO #6  TABLA DE MULTIPLICAR

        // Pedir el número base
        System.out.print("Ingresa un número para mostrar su tabla de multiplicar: ");
        int numero = es.nextInt();

        // Preguntar hasta qué número mostrar la tabla
        System.out.print("¿Hasta qué número deseas mostrar la tabla? (por defecto es 10): ");
        int limite = es.nextInt();

        // Si el usuario ingresa un número menor o igual a 0, usamos 10 como límite
        if (limite <= 0) {
            limite = 10;
        }

        // Mostrar la tabla de multiplicar
        System.out.println("Tabla de multiplicar del " + numero + " hasta " + limite + ":");
        for (int i = 1; i <= limite; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

         */

        /*
        // ------------ EJERCICIO # 7 NUMEROS PARES ENTRES 1 Y 100

        int contador = 0; // para contar los pares

        System.out.println("Números pares entre 1 y 100:");

        // Bucle for del 1 al 100
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) { // condición de número par
                System.out.print(i + " ");
                contador++;
            }
        }

        // Mostrar cuántos pares hay
        System.out.println("\nCantidad de números pares: " + contador);
         */

        /*
        // ----------       EJERCICIO #8 ---- Suma hasta que el usuario diga “no”
        int suma = 0, contador =0;
        String respuesta;

        System.out.println("Programa de suma. Escribe 'no' para terminar.");

        // Bucle while
        while (true) {
            System.out.print("Ingresa un número (o 'no' para salir): ");
            respuesta = es.next();

            // Condición de salida
            if (respuesta.equalsIgnoreCase("no")) {
                break;
            }

            // Convertir a número y acumular
            try {
                int numero = Integer.parseInt(respuesta);
                suma += numero;
                contador++;
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingresa un número o 'no'.");
            }
        }

        // Mostrar resultados
        System.out.println("La suma total es: " + suma);
        System.out.println("Cantidad de números ingresados: " + contador);

         */
        /*
        //------- EJERCICIO #9 --- ADIVINA EL NUMERO

        Random rand = new Random();

        // Generar número aleatorio entre 1 y 50
        int numeroSecreto = rand.nextInt(50) + 1; // devuelve 1-50
        int intento;
        int contador = 0;

        System.out.println("🎯 Adivina el número (entre 1 y 50)");

        // Bucle hasta que el usuario acierte
        do {
            System.out.print("Ingresa tu intento: ");
            intento = es.nextInt();
            contador++;

            if (intento < numeroSecreto) {
                System.out.println("El número secreto es mayor.");
            } else if (intento > numeroSecreto) {
                System.out.println("El número secreto es menor.");
            } else {
                System.out.println("¡Correcto! 🎉 Has adivinado el número.");
                System.out.println("Número de intentos: " + contador);
            }
        } while (intento != numeroSecreto);
         */
        // ------ EJERCICIO # 10 menu interactivo

        int opcion;

        do {
            // Mostrar menú
            System.out.println("\n===== MENÚ INTERACTIVO =====");
            System.out.println("1️⃣ Sumar dos números");
            System.out.println("2️⃣ Restar dos números");
            System.out.println("3️⃣ Multiplicar dos números");
            System.out.println("4️⃣ Salir");
            System.out.print("Elige una opción: ");
            opcion = es.nextInt();

            // Si elige salir, no pedimos números
            if (opcion >= 1 && opcion <= 3) {
                System.out.print("Ingresa el primer número: ");
                int a = es.nextInt();
                System.out.print("Ingresa el segundo número: ");
                int b = es.nextInt();

                switch (opcion) {
                    case 1:
                        System.out.println("Resultado: " + (a + b));
                        break;
                    case 2:
                        System.out.println("Resultado: " + (a - b));
                        break;
                    case 3:
                        System.out.println("Resultado: " + (a * b));
                        break;
                }
            } else if (opcion == 4) {
                System.out.println("Saliendo del programa...");
            } else {
                System.out.println("Opción inválida. Intenta de nuevo.");
            }

        } while (opcion != 4);

    }// FIN DE MAIN
}// FIN DE LA CLASE MAIN