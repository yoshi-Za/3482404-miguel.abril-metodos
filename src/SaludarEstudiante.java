public class SaludarEstudiante {

    public static void main(String[] args) {
        saludarEstudiante("Miguel", 18);
    }

    public static void saludarEstudiante(String nombre, int edad) {
        System.out.println("Hola " + nombre);
        System.out.println("Tienes " + edad + " años.");
    }
}