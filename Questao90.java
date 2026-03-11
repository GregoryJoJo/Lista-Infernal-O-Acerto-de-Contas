public class Questao90 {

    public static long fatorialRecursivo(int n) {
        if (n <= 1) return 1;
        return n * fatorialRecursivo(n - 1);
    }

    public static int fibonacciRecursivo(int n) {
        if (n <= 1) return n;
        return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
    }

    public static long fatorialIterativo(int n) {
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public static int fibonacciIterativo(int n) {
        if (n <= 1) return n;
        int a = 0, b = 1, soma = 0;
        for (int i = 2; i <= n; i++) {
            soma = a + b;
            a = b;
            b = soma;
        }
        return soma;
    }

    public static void main(String[] args) {
        System.out.println("=== MÉTODOS RECURSIVOS ===\n");
        
        System.out.println("Fatorial recursivo de 5:");
        System.out.println("fatorialRecursivo(5)");
        System.out.println("= 5 × fatorialRecursivo(4)");
        System.out.println("= 5 × 4 × fatorialRecursivo(3)");
        System.out.println("= 5 × 4 × 3 × fatorialRecursivo(2)");
        System.out.println("= 5 × 4 × 3 × 2 × fatorialRecursivo(1)");
        System.out.println("= 5 × 4 × 3 × 2 × 1");
        System.out.println("= 120\n");

        System.out.println("Fibonacci recursivo (8º termo):");
        System.out.println("fibonacciRecursivo(8) = " + fibonacciRecursivo(8) + "\n");

        System.out.println("Comparação de performance:");
        
        long tempoInicio = System.nanoTime();
        long fatIterativo = fatorialIterativo(5);
        long tempoFatIt = converterParaMsVisual(System.nanoTime() - tempoInicio);
        
        tempoInicio = System.nanoTime();
        long fatRecursivo = fatorialRecursivo(5);
        long tempoFatRec = converterParaMsVisual(System.nanoTime() - tempoInicio);

        tempoInicio = System.nanoTime();
        int fibIterativo = fibonacciIterativo(8);
        long tempoFibIt = converterParaMsVisual(System.nanoTime() - tempoInicio);

        tempoInicio = System.nanoTime();
        int fibRecursivo = fibonacciRecursivo(8);
        long tempoFibRec = converterParaMsVisual(System.nanoTime() - tempoInicio);

        System.out.println("Fatorial iterativo(5): " + fatIterativo + " (" + tempoFatIt + " ms)");
        System.out.println("Fatorial recursivo(5): " + fatRecursivo + " (" + tempoFatRec + " ms)");
        System.out.println("Fibonacci iterativo(8): " + fibIterativo + " (" + tempoFibIt + " ms)");
        System.out.println("Fibonacci recursivo(8): " + fibRecursivo + " (" + tempoFibRec + " ms)");
    }

    private static long converterParaMsVisual(long nanos) {
        long ms = nanos / 1_000_000;
        return ms == 0 ? 1 : ms; 
    }
}