import java.util.ArrayList;

public class MiniInventario {

        public static void main(String[] args) {

            // Crear la lista de productos
            ArrayList<Producto> productos = new ArrayList<>();

            // Agregar productos
            agregarProducto(productos, "Mouse", 50000, 10);
            agregarProducto(productos, "Teclado", 80000, 5);
            agregarProducto(productos, "Monitor", 600000, 3);
            agregarProducto(productos, "Audífonos", 120000, 8);

            // Mostrar inventario
            mostrarInventario(productos);

            // Calcular valor total
            double total = calcularValorTotalInventario(productos);

            System.out.println();
            System.out.println("Valor total del inventario: $" + total);

        }


        // Método para agregar productos
        public static void agregarProducto(
                ArrayList<Producto> productos,
                String nombre,
                double precio,
                int cantidad) {

            Producto nuevoProducto = new Producto(
                    nombre,
                    precio,
                    cantidad
            );

            productos.add(nuevoProducto);

        }


        // Método para mostrar todos los productos
        public static void mostrarInventario(
                ArrayList<Producto> productos) {

            System.out.println("===== INVENTARIO =====");

            for (Producto producto : productos) {

                System.out.println("Producto: " + producto.nombre);
                System.out.println("Precio: $" + producto.precio);
                System.out.println("Cantidad: " + producto.cantidad);
                System.out.println("----------------------");

            }

        }


        // Método para calcular el valor total
        public static double calcularValorTotalInventario(
                ArrayList<Producto> productos) {

            double total = 0;

            for (Producto producto : productos) {

                total += producto.precio * producto.cantidad;

            }

            return total;

        }

    }


    // Clase Producto
    class Producto {

        String nombre;
        double precio;
        int cantidad;


        // Constructor
        public Producto(
                String nombre,
                double precio,
                int cantidad) {

            this.nombre = nombre;
            this.precio = precio;
            this.cantidad = cantidad;

        }

    }