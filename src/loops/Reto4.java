package loops;

import java.util.Scanner;

public class Reto4 {
    public static void main(String[] args){

        System.out.println("¡Hola! Hoy vamos a calcular tu prima mensual que debes pagar este mes a tu seguro.");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Para poder empezar: ¿Cuál es tu edad? ");
        int edad = scanner.nextInt();

        System.out.println("Y para continuar podrias decirme: ¿Cuál es tu ingreso mensual?" );
        double ingresoMensual = scanner.nextDouble();


        if (edad > 70) {
            // Cambié el signo a >= y corregí las llaves
            if (ingresoMensual >= 300.00) {
                System.out.println("El monto total de tu prima es de: $" + (500.00 * 1.10));
            } else {
                System.out.println("El monto total de tu prima es de: $" + (500.00 * 1.05));
            }
        } else if (edad >= 50) {
            if (ingresoMensual >= 300.00) {
                System.out.println("El monto total de tu prima es de: $" + (400.00 * 1.10));
            } else {
                System.out.println("El monto total de tu prima es de: $" + (400.00 * 1.05));
            }
        } else if (edad >= 30) {
            if (ingresoMensual >= 300.00) {
                System.out.println("El monto total de tu prima es de: $" + (250.00 * 1.10));
            } else {
                System.out.println("El monto total de tu prima es de: $" + (250.00 * 1.05));
            }
        } else if (edad > 0) {
            if (ingresoMensual >= 300.00) {
                System.out.println("El monto total de tu prima es de: $" + (100.00 * 1.10));
            } else {
                System.out.println("El monto total de tu prima es de: $" + (100.00 * 1.05));
            }
        } else {
            System.out.println("Entrada no válida");
        }

        scanner.close();
    }
}