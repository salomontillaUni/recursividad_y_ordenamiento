public class RecursividadAvanzada {

    public static void main(String[] args) {
        int numero = 12321;
        int nFibo = 8;

        System.out.println("Número: " + numero);
        System.out.println("Suma de dígitos: " + sumaDigitos(numero));
        System.out.println("Número invertido: " + invertirNumero(numero));
        System.out.println("¿Es palíndromo?: " + esPalindromo(numero));
        System.out.print("Serie Fibonacci hasta " + nFibo + ": ");
        for (int i = 0; i < nFibo; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }

    // 1️⃣ SUMA DE DÍGITOS
    public static int sumaDigitos(int n) {
        if (n<10) return n;
        return n % 10 + sumaDigitos(n / 10);
    }

    // 2️⃣ INVERTIR NÚMERO
    public static int invertirNumero(int n) {
        return invertirNumeroAux(n, 0);
    }

    private static int invertirNumeroAux(int n, int invertido) {
        if (n == 0) {
            return invertido; // caso base
        } else {
            return invertirNumeroAux(n / 10, invertido * 10 + n % 10);
        }
    }

    // 3️⃣ PALÍNDROMO (usa invertirNumero)
    public static boolean esPalindromo(int n) {
        return n == invertirNumero(n);
    }

    // 4️⃣ FIBONACCI
    public static int fibonacci(int n) {
        if (n == 0) return 0;     // caso base 1
        if (n == 1) return 1;     // caso base 2
        return fibonacci(n - 1) + fibonacci(n - 2); // recursión
    }
}

