import java.util.Scanner;
import java.util.ArrayList;

public class Questao72 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = {
            {1,  4,  7, 11},
            {2,  5,  8, 12},
            {3,  6,  9, 16}
        };

        System.out.println("Matriz ordenada:");
        for (int[] linha : matriz) {
            for (int num : linha) {
                System.out.printf("%2d ", num);
            }
            System.out.println();
        }

        System.out.print("\nDigite o valor a buscar: ");
        int alvo = scanner.nextInt();
        
        System.out.println("\nBuscando " + alvo + " na matriz ordenada...");
        
        int linha = 0;
        int coluna = matriz[0].length - 1; 
        int comparacoes = 0;
        boolean encontrado = false;
        ArrayList<String> caminho = new ArrayList<>();

        while (linha < matriz.length && coluna >= 0) {
            comparacoes++;
            caminho.add("(" + linha + "," + coluna + ")");
            
            if (matriz[linha][coluna] == alvo) {
                encontrado = true;
                break;
            } else if (matriz[linha][coluna] > alvo) {
                coluna--; 
            } else {
                linha++;  
            }
        }

        System.out.print("Caminho: ");
        for (int i = 0; i < caminho.size(); i++) {
            System.out.print(caminho.get(i));
            if (i < caminho.size() - 1) {
                System.out.print(" → ");
            }
        }
        
        if (encontrado) {
            System.out.println(" → Encontrado!");
            System.out.println("Valor " + alvo + " encontrado na posição [" + linha + "][" + coluna + "]");
        } else {
            System.out.println(" → Fim do caminho.");
            System.out.println("Valor " + alvo + " não encontrado na matriz.");
        }
        
        System.out.println("Comparações realizadas: " + comparacoes);
        scanner.close();
    }
}