package loops;

public class Reto6 {
    public static void main(String[] args){


        int a = 0, b= 1;

        for (int i = 0; i < 20; i++){
            System.out.println( a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }

    }

}
