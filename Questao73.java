import java.util.Random;

public class Questao73 {
    public static void main(String[] args) {
        System.out.println("Gerando campo minado 5x5 com 5 minas...\n");
        
        int tamanho = 5;
        int minas = 5;
        char[][] campo = new char[tamanho][tamanho];
        Random random = new Random();

        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                campo[i][j] = ' ';
            }
        }

        int minasColocadas = 0;
        while (minasColocadas < minas) {
            int l = random.nextInt(tamanho);
            int c = random.nextInt(tamanho);
            if (campo[l][c] != 'M') {
                campo[l][c] = 'M';
                minasColocadas++;
            }
        }

        int[] direcoesLinha = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] direcoesColuna = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                if (campo[i][j] != 'M') {
                    int minasAoRedor = 0;
                    for (int k = 0; k < 8; k++) {
                        int vizinhoLinha = i + direcoesLinha[k];
                        int vizinhoColuna = j + direcoesColuna[k];
                        
                        if (vizinhoLinha >= 0 && vizinhoLinha < tamanho && 
                            vizinhoColuna >= 0 && vizinhoColuna < tamanho) {
                            if (campo[vizinhoLinha][vizinhoColuna] == 'M') {
                                minasAoRedor++;
                            }
                        }
                    }
                    if (minasAoRedor > 0) {
                        campo[i][j] = (char) (minasAoRedor + '0'); 
                    }
                }
            }
        }

        System.out.println("Campo Minado (5x5):");
        System.out.print("   ");
        for (int j = 0; j < tamanho; j++) System.out.print(j + " ");
        System.out.println();

        for (int i = 0; i < tamanho; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < tamanho; j++) {
                System.out.print(campo[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nLegenda: M=Mina, números=minas adjacentes");
        System.out.println("Total de minas: " + minas);
    }
}