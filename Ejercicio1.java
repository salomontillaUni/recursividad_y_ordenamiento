import java.util.Random;

public class Ejercicio1 {
    public static void main(String[] args) {
        int tamaño = 5000;
        int[] arregloOriginal = generarArreglo(tamaño);

        // Creamos copias para no alterar el original entre pruebas
        int[] burbuja = arregloOriginal.clone();
        int[] seleccion = arregloOriginal.clone();
        int[] insercion = arregloOriginal.clone();
        int[] merge = arregloOriginal.clone();
        int[] quick = arregloOriginal.clone();

        System.out.println("Comparación de tiempos de algoritmos de ordenamiento:");
        System.out.println("------------------------------------------------------");

        medirTiempo("Burbuja", () -> burbujaSort(burbuja));
        medirTiempo("Selección", () -> seleccionSort(seleccion));
        medirTiempo("Inserción", () -> insercionSort(insercion));
        medirTiempo("MergeSort", () -> mergeSort(merge, 0, merge.length - 1));
        medirTiempo("QuickSort", () -> quickSort(quick, 0, quick.length - 1));
    }

    // Generar arreglo con números aleatorios entre 1 y 10000
    public static int[] generarArreglo(int tamaño) {
        Random random = new Random();
        int[] arreglo = new int[tamaño];
        for (int i = 0; i < tamaño; i++) {
            arreglo[i] = random.nextInt(10000) + 1;
        }
        return arreglo;
    }

    // Método genérico para medir tiempos
    public static void medirTiempo(String nombre, Runnable metodo) {
        long inicio = System.currentTimeMillis();
        metodo.run();
        long fin = System.currentTimeMillis();
        System.out.println(nombre + ": " + (fin - inicio) + " ms");
    }

    // -------------------------
    // Métodos de ordenamiento
    // -------------------------

    public static void burbujaSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void seleccionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static void insercionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static void mergeSort(int[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int medio = (inicio + fin) / 2;
            mergeSort(arr, inicio, medio);
            mergeSort(arr, medio + 1, fin);
            merge(arr, inicio, medio, fin);
        }
    }

    public static void merge(int[] arr, int inicio, int medio, int fin) {
        int[] listAux = new int[fin - inicio + 1];
        int izq = inicio, der = medio + 1, indAux = 0;

        // Mezclar ambas mitades ordenadas
        while (izq <= medio && der <= fin) {
            if (arr[izq] <= arr[der]) {
                listAux[indAux++] = arr[izq++];
            } else {
                listAux[indAux++] = arr[der++];
            }
        }

        // Copiar los elementos restantes de la mitad izquierda
        while (izq <= medio) {
            listAux[indAux++] = arr[izq++];
        }

        // Copiar los elementos restantes de la mitad derecha
        while (der <= fin) {
            listAux[indAux++] = arr[der++];
        }

        // Copiar de vuelta al arreglo original
        for (int k = 0; k < listAux.length; k++) {
            arr[inicio + k] = listAux[k];
        }
    }


    public static void quickSort(int[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int pivot = ubicarPivote(arr, inicio, fin);
            quickSort(arr, inicio, pivot - 1);
            quickSort(arr, pivot + 1, fin);
        }
    }

    public static int ubicarPivote(int[] arr, int ini, int fin) {
        while (ini < fin) {
            int pivot = arr[ini];

            //chequear derecha
            while (arr[fin] >= pivot && ini < fin) {
                fin--;
            }
            int temp = arr[fin];
            arr[fin] = pivot;
            arr[ini] = temp;

            //chequear izquierda
            while (arr[ini] <= pivot && ini < fin) {
                ini++;
            }
            temp = arr[ini];
            arr[ini] = pivot;
            arr[fin] = temp;

        }
        return ini;
    }

}

