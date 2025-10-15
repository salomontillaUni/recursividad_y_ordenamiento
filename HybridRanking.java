import java.util.Arrays;

public class HybridRanking {
    public static void main(String[] args) {
        int[] arr = new int[15];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int) (Math.random() * 10);
        }
        System.out.println("Array Original:");
        System.out.println(Arrays.toString(arr));
        // Usar Merge Sort para dividir y luego Bubble Sort para ordenar subarrays pequeños
        mergeSortHibrido(arr, 0, arr.length - 1);
        System.out.println("Array Ordenado:");
        System.out.println(Arrays.toString(arr));

    }

    public static void mergeSortHibrido(int[] arr, int inicio, int fin) {
        // Si el subconjunto tiene menos de 5 elementos, usa BubbleSort
        if (fin - inicio + 1 < 5) {
            bubbleSort(arr, inicio, fin);
            System.out.println("Usando Burbuja para: " + Arrays.toString(Arrays.copyOfRange(arr, inicio, fin + 1)));
            return;
        }

        if (inicio < fin) {
            int medio = (inicio + fin) / 2;
            System.out.println("Izquierda: " + Arrays.toString(Arrays.copyOfRange(arr, inicio, medio)));
            System.out.println("Derecha: " + Arrays.toString(Arrays.copyOfRange(arr, medio + 1, fin + 1)));
            mergeSortHibrido(arr, inicio, medio);
            mergeSortHibrido(arr, medio + 1, fin);

            merge(arr, inicio, medio, fin);
            System.out.println("Mezclando: " + Arrays.toString(Arrays.copyOfRange(arr, inicio, fin + 1)));
        }
    }

    public static void merge(int[] arr, int inicio, int medio, int fin) {
        int[] listAux = new int[fin - inicio + 1];
        int izq = inicio, der = medio + 1, indAux = 0;

        // Mezclar ambas mitades ordenadas
        while (izq <= medio && der <= fin) {
            if (arr[izq] <= arr[der]) {
                listAux[indAux] = arr[izq];
                indAux++;
                izq++;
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

    public static void bubbleSort(int[] arr, int inicio, int fin) {
        for (int i = inicio; i < fin; i++) {
            for (int j = inicio; j < fin - (i - inicio); j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

}
