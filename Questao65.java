public class Questao65 {
    public static void main(String[] args) {
        int[][] matriz = {
            {23, 45, 12},
            {67, 89, 34},
            {56, 78, 91}
        };

        int maiorValor = matriz[0][0];
        int posicaoLinha = 0;
        int posicaoColuna = 0;

        System.out.println("Matriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%2d ", matriz[i][j]);
                
                if (matriz[i][j] > maiorValor) {
                    maiorValor = matriz[i][j];
                    posicaoLinha = i;
                    posicaoColuna = j;
                }
            }
            System.out.println();
        }

        System.out.println("\nMaior elemento: " + maiorValor);
        System.out.println("Posição: linha " + posicaoLinha + ", coluna " + posicaoColuna);
    }
}