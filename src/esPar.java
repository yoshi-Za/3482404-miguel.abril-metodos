public class esPar {

    public static void main(String[] args) {

        int numero = 8;

        if (esPar(numero)) {
            System.out.println("El número " + numero + " es par.");
        } else {
            System.out.println("El número " + numero + " es impar.");
        }

    }

    public static boolean esPar(int numero) {

        return numero % 2 == 0;

    }
}