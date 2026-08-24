public class CompararNotas {

    public static void main(String[] args) {

        // Creamos un objeto Estudiante
        Estudiante estudiante1 = new Estudiante(4.5);

        // Método de instancia
        estudiante1.mostrarBoletin();

        // Método static
        double mayor = Estudiante.compararNotas(4.5, 3.8);

        System.out.println("La mayor nota es: " + mayor);

    }
}


// Clase Estudiante
class Estudiante {

    double nota;

    // Constructor
    public Estudiante(double nota) {

        this.nota = nota;

    }

    // Método de instancia
    public void mostrarBoletin() {

        System.out.println("Nota del estudiante: " + this.nota);

    }

    // Método static
    public static double compararNotas(double n1, double n2) {

        if (n1 > n2) {
            return n1;
        } else {
            return n2;
        }

    }
}