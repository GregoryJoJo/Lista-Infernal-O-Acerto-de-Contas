import java.util.Scanner;

public class Questao70 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] tabuleiro = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };
        
        char jogadorAtual = 'X';
        boolean jogoAcabou = false;
        int jogadas = 0;

        while (!jogoAcabou) {
            imprimirTabuleiro(tabuleiro);
            System.out.println("\nJogador da vez: " + jogadorAtual);
            System.out.print("Jogador " + jogadorAtual + ", digite linha e coluna (0-2): ");
            
            int linha = scanner.nextInt();
            int coluna = scanner.nextInt();

            if (linha >= 0 && linha <= 2 && coluna >= 0 && coluna <= 2 && tabuleiro[linha][coluna] == ' ') {
                tabuleiro[linha][coluna] = jogadorAtual;
                jogadas++;

                if (verificarVitoria(tabuleiro, jogadorAtual)) {
                    imprimirTabuleiro(tabuleiro);
                    System.out.println("\nO jogador " + jogadorAtual + " venceu!");
                    jogoAcabou = true;
                } else if (jogadas == 9) {
                    imprimirTabuleiro(tabuleiro);
                    System.out.println("\nEmpate! Deu velha.");
                    jogoAcabou = true;
                } else {
                    jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
                }
            } else {
                System.out.println("Jogada inválida! Posição ocupada ou fora dos limites. Tente novamente.");
            }
        }
        scanner.close();
    }

    private static void imprimirTabuleiro(char[][] tab) {
        System.out.println("\nTabuleiro:");
        System.out.println("   0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + tab[i][j] + " ");
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("  -----------");
        }
    }

    private static boolean verificarVitoria(char[][] tab, char j) {
        for (int i = 0; i < 3; i++) {
            if ((tab[i][0] == j && tab[i][1] == j && tab[i][2] == j) ||
                (tab[0][i] == j && tab[1][i] == j && tab[2][i] == j)) {
                return true;
            }
        }
        if ((tab[0][0] == j && tab[1][1] == j && tab[2][2] == j) ||
            (tab[0][2] == j && tab[1][1] == j && tab[2][0] == j)) {
            return true;
        }
        return false;
    }
}