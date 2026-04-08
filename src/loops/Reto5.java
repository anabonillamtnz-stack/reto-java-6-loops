package loops;

import java.util.Scanner;

public class Reto5 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
            //Entrada para el usuario

            System.out.println("¡Hola, bienvenido a tu banco!");
            System.out.println("Para iniciar sesión, ingresa tu nombre de usuario: ");
            String nombreUsuario = scanner.nextLine();

            System.out.println("Ahora ingresa tu contraseña: ");
            String contrasena = scanner.nextLine();

            //Declaración de variables

            double saldo = 2567.87;

            int option;

            //Menú

        do {
            System.out.println("---Menú---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Consultar últimos movimientos");
            System.out.println("5. Convertir divisas");
            System.out.println("6. Salir (presione 0)");

            System.out.println("¡Bienvenid@ " + nombreUsuario + "! " + "Selecciona una opción del menú: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Elegiste consultar saldo");
                    System.out.println("Tu saldo disponible es de: $" + saldo);
                    break;
                case 2:
                    System.out.println("Elegiste ingresar dinero. \n ¿Cuánto deseas ingresar?: ");
                    double ingresar = scanner.nextDouble();
                    saldo = saldo + ingresar;
                    System.out.println("Tu nuevo saldo disponible es de: $" + saldo);
                    break;
                case 3:
                    System.out.println("Elegiste retirar dinero. \n ¿Cuánto deseas retirar?: ");
                    double retiro = scanner.nextDouble();
                    if (retiro <= saldo) {
                        saldo = saldo - retiro;
                        System.out.println("Retiro realizado, tu saldo restante es de: $" + saldo);
                    }else {
                        System.out.println("No cuentas con el saldo suficiente para tu retiro");
                    }
                    break;
                case 4:
                    System.out.println("Elegiste consultar últimos movimientos: " + option);
                    break;
                case 5:
                    System.out.println("Elegiste convertir divisas: ");
                    System.out.println("1. MXN a USD");
                    System.out.println("2. USD a MXN");
                    System.out.println("3. MXN a EUR");
                    System.out.println("4. EUR a MXN");
                    System.out.println("5. USD a EUR");
                    System.out.println("6. EUR a USD");
                    System.out.print("Selecciona una opción: ");
                    int optionDiv = scanner.nextInt();

                    System.out.println("¿Cuál es la cantidad que deseas convertir?: ");
                    double cantidad = scanner.nextDouble();

                    switch (optionDiv) {
                        case 1:
                            System.out.println("Conversor entre MXN a USD");
                            System.out.println("Tu saldo en USD es de: $" + (cantidad * 0.57) + "USD");
                            break;
                        case 2:
                            System.out.println("Conversor entre USD a MXN");
                            System.out.println("Tu saldo en USD es de: $" + (cantidad * 17.49) + "MXN");
                            break;
                        case 3:
                            System.out.println("Conversor entre MXN a EUR");
                            System.out.println("Tu saldo en USD es de: $" + (cantidad * 0.049) + "EUR");
                            break;
                        case 4:
                            System.out.println("Conversor entre EUR a MXN");
                            System.out.println("Tu saldo en USD es de: $" + (cantidad * 20.46) + "MXN");
                            break;
                        case 5:
                            System.out.println("Conversor entre USD a EUR");
                            System.out.println("Tu saldo en USD es de: $" + (cantidad * 0.86) + "EUR");
                            break;
                        case 6:
                            System.out.println("Conversor entre EUR a USD");
                            System.out.println("Tu saldo en USD es de: $" + (cantidad * 1.17) + "USD");
                            break;
                    }
                case 0:
                    System.out.println("Saliendo... ¡Hasta pronto!");
                default:
                    System.out.println("Opción no válida, intenta de nuevo");
            }
        }while(option != 0);




    }
}
