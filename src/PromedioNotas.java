public class PromedioNotas {

    public static void main(String[] args) {

        double promedioDosNotas = calcularPromedio(4.0, 5.0);

        double[] notas = {4.0, 3.5, 5.0, 4.5};
        double promedioVariasNotas = calcularPromedio(notas);

        System.out.println("Promedio de dos notas: " + promedioDosNotas);
        System.out.println("Promedio de varias notas: " + promedioVariasNotas);

    }

    // Método que recibe dos notas
    public static double calcularPromedio(double nota1, double nota2) {

        return (nota1 + nota2) / 2;

    }

    // Método sobrecargado que recibe un arreglo
    public static double calcularPromedio(double[] notas) {

        double suma = 0;

        for (double nota : notas) {
            suma += nota;
        }

        return suma / notas.length;

    }
}