package loops;

import java.util.Random;
import java.util.Scanner;

public class Reto3 {

    public static void main(String[] args) {

        System.out.println("¡Adivina el número que estoy pensando! ");
        System.out.println("Pensaré en un número del 1 al 10 y tu adivinarás cual es.");

        Scanner scanner = new Scanner(System.in);

        //Generación de numeros random del 1 al 10

        Random random = new Random();
        int number = random.nextInt(10) +1;

        int numUsuario;

        do {
            System.out.println("Pensando el número...");
            System.out.println("Introduce el número que crees estoy pensando: ");
            numUsuario = scanner.nextInt();

            if (numUsuario == number) {
                System.out.println("¡Felicidades, adivinaste mi número!");
            } else if (numUsuario < number) {
                System.out.println("El número es mayor que " + numUsuario);
            } else {
                System.out.println("El número es menor que " + numUsuario);
            }
        }while (numUsuario != number);
    }
}
