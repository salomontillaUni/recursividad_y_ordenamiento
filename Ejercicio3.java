import java.util.Random;

public class Ejercicio3 {
    public static void main(String[] args) {
        Random rand = new Random();
        int[][] matriz = new int[3][3];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = rand.nextInt(10) + 1;
            }
        }
        System.out.println("Matriz Original:");
        imprimirMatriz(matriz);

        int suma = sumaElementosRecursiva(matriz, 0, 0);
        System.out.println("Suma de elementos: " + suma);
        System.out.println("Suma diagonal principal: " + sumaDiagonalPrincipal(matriz, 0));
        System.out.println("Suma diagonal inversa: " + sumaDiagonalInversa(matriz, 0));

    }
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] ints : matriz) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();
        }
    }

    public static int sumaElementosRecursiva(int[][] matriz, int fila, int col){
        if(fila == matriz.length) return 0;
        if(col == matriz[fila].length) return sumaElementosRecursiva(matriz, fila + 1, 0);
        return matriz[fila][col] + sumaElementosRecursiva(matriz, fila, col + 1);
    }

    // Suma de la diagonal principal (posiciones [i][i])
    public static int sumaDiagonalPrincipal(int[][] matriz, int i) {
        if (i == matriz.length) {
            return 0; // Caso base: ya recorrimos la diagonal
        }
        return matriz[i][i] + sumaDiagonalPrincipal(matriz, i + 1);
    }

    // Suma de la diagonal inversa (posiciones [i][n - 1 - i])
    public static int sumaDiagonalInversa(int[][] matriz, int i) {
        if (i == matriz.length) {
            return 0;
        }
        return matriz[i][matriz.length - 1 - i] + sumaDiagonalInversa(matriz, i + 1);
    }
}
