public class PromedioClase {

    public static void main(String[] args) {

        double[] calificaciones = {
                4.5,
                3.8,
                4.2,
                5.0,
                3.5
        };

        double promedio = calcularPromedioClase(calificaciones);

        System.out.println("El promedio de la clase es: " + promedio);

    }

    public static double calcularPromedioClase(double[] calificaciones) {

        double suma = 0;

        for (double calificacion : calificaciones) {

            suma += calificacion;

        }

        return suma / calificaciones.length;

    }
}