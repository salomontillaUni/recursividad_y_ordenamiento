import java.util.Arrays;

class Producto {
    int codigo;
    String nombre;
    double precio;

    public Producto(int codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return String.format("Código: %d | Nombre: %-10s | Precio: %.2f", codigo, nombre, precio);
    }
}

public class Ejercicio6 {

    public static void main(String[] args) {
        Producto[] productos = {
                new Producto(101, "Mouse", 25.0),
                new Producto(102, "Teclado", 40.0),
                new Producto(103, "Pantalla", 300.0),
                new Producto(104, "USB", 15.0),
                new Producto(105, "Cargador", 40.0),
                new Producto(106, "Laptop", 900.0),
                new Producto(107, "Parlante", 60.0),
                new Producto(108, "Cable", 15.0),
                new Producto(109, "Audífonos", 25.0),
                new Producto(110, "MousePad", 10.0),
                new Producto(111, "Tablet", 300.0),
                new Producto(112, "Celular", 600.0),
                new Producto(113, "Impresora", 250.0),
                new Producto(114, "SSD", 100.0),
                new Producto(115, "HDD", 100.0),
                new Producto(116, "Router", 60.0),
                new Producto(117, "Monitor", 300.0),
                new Producto(118, "Adaptador", 40.0),
                new Producto(119, "Webcam", 60.0),
                new Producto(120, "Microfono", 60.0)
        };

        System.out.println("=== LISTA ORIGINAL ===");
        for (Producto p : productos)
            System.out.println(p);

        // Paso 1: QuickSort por precio
        quickSortPorPrecio(productos, 0, productos.length - 1);

        // Paso 2: Inserción entre los de igual precio, por nombre
        insercionPorNombre(productos);

        System.out.println("\n=== LISTA ORDENADA ===");
        for (Producto p : productos)
            System.out.println(p);
    }

    // ---------- QUICK SORT POR PRECIO ----------
    public static void quickSortPorPrecio(Producto[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int pivotIndex = particion(arr, inicio, fin);
            quickSortPorPrecio(arr, inicio, pivotIndex - 1);
            quickSortPorPrecio(arr, pivotIndex + 1, fin);
        }
    }

    private static int particion(Producto[] arr, int ini, int fin) {
        double pivot = arr[ini].precio;
        int izquierda = ini;
        int derecha = fin;

        while (izquierda < derecha) {

            // Buscar un elemento mayor o igual al pivote desde la izquierda
            while (izquierda < derecha && arr[izquierda].precio <= pivot) {
                izquierda++;
            }

            // Buscar un elemento menor al pivote desde la derecha
            while (arr[derecha].precio > pivot) {
                derecha--;
            }

            // Intercambiar si aún no se cruzan
            if (izquierda < derecha) {
                Producto temp = arr[izquierda];
                arr[izquierda] = arr[derecha];
                arr[derecha] = temp;
            }
        }

        // Colocar el pivote en su posición final
        Producto temp = arr[ini];
        arr[ini] = arr[derecha];
        arr[derecha] = temp;

        return derecha; // Nueva posición del pivote
    }


    // ---------- INSERCIÓN POR NOMBRE ENTRE IGUALES ----------
    public static void insercionPorNombre(Producto[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Producto actual = arr[i];
            int j = i - 1;

            // Solo ordena por nombre si los precios son iguales
            while (j >= 0 && arr[j].precio == actual.precio &&
                    arr[j].nombre.compareToIgnoreCase(actual.nombre) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = actual;
        }
    }
}

