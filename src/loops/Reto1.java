package loops;

import java.util.Random;
import java.util.Scanner;

public class Reto1 {
    public static void main(String[] args){

        System.out.println("¡Bienvenido al generador de número ganador al azar!");


        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el numero mínimo de participantes: ");
        int minimo = scanner.nextInt();
        System.out.println("Ingresa el numero máximo de participantes: ");
        int maximo = scanner.nextInt();

        Random aleatorio = new Random();
        int numAleatorio = aleatorio.nextInt((maximo-minimo) + 1) + minimo;
        System.out.println("El número ganador es: " + numAleatorio);

        scanner.close();

    }
}
