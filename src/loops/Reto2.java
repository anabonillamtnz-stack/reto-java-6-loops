package loops;

import java.util.Scanner;

public class Reto2 {
    public static void main(String[] args) {

        System.out.println("¡Hola, bienvenido a: ¡¿Mi texto es un palindromo?!" );

        Scanner scanner = new Scanner(System.in);
        System.out.println("A continuación introduce tu texto todo en minúsculas y sin espacios: ");
        String texto = scanner.nextLine();

        //Se invierte el texto proporcionado
        String inversaTexto = "";
        for ( int  i  = texto.length() - 1 ; i >= 0 ; i--) {
            inversaTexto = inversaTexto + texto.charAt(i);
        }

        // Compara el texto invertido con el texto original
        if (texto.equals(inversaTexto)) {
            System.out.println( "El texto es un palíndromo." );
        } else {
            System.out.println( "Tu texto no es un palíndromo." );
        }
    }
}
