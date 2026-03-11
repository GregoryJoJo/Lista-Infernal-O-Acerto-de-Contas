public class Questao64 {
    public static void main(String[] args) {
        int[][] matriz = {
            {5, 8, 12},
            {15, 3, 7},
            {9, 11, 6}
        };
        int somaTotal = 0;

        System.out.println("Matriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%2d ", matriz[i][j]);
                somaTotal += matriz[i][j];
            }
            System.out.println();
        }

        System.out.println("\nSoma de todos os elementos: " + somaTotal);
    }
}