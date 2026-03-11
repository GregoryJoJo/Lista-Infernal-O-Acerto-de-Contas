public class Questao69 {
    public static void main(String[] args) {
        int[][] A = {
            {1, 2, 3},
            {4, 5, 6}
        };
        
        int[][] B = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        int linhasA = A.length;
        int colunasA = A[0].length;
        int linhasB = B.length;
        int colunasB = B[0].length;

        System.out.println("Matriz A (2x3):");
        imprimirMatriz(A);
        
        System.out.println("\nMatriz B (3x2):");
        imprimirMatriz(B);

        if (colunasA != linhasB) {
            System.out.println("\nErro: Não é possível multiplicar. O número de colunas de A deve ser igual ao número de linhas de B.");
            return;
        }

        int[][] C = new int[linhasA][colunasB];

        for (int i = 0; i < linhasA; i++) {
            for (int j = 0; j < colunasB; j++) {
                for (int k = 0; k < colunasA; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        System.out.println("\nMatriz C = A × B (2x2):");
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                System.out.printf("%3d ", C[i][j]);
            }
            System.out.println();
        }
    }

    private static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%2d ", matriz[i][j]);
            }
            System.out.println();
        }
    }
}