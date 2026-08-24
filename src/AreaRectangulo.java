public class AreaRectangulo {

    public static void main(String[] args) {

        double area = calcularAreaRectangulo(5, 3);

        System.out.println("El área es: " + area);
    }

    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;
    }
}
