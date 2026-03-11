import java.util.Arrays;
import java.util.Scanner;

public class Questao52 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = {5, 12, 18, 25, 33, 47, 56, 69, 78, 84};
        
        System.out.println("Array ordenado: " + Arrays.toString(array));
        System.out.print("Digite o valor a buscar: ");
        int valorBusca = scanner.nextInt();
        
        System.out.println("\nBusca binária por " + valorBusca + ":");
        
        int inicio = 0;
        int fim = array.length - 1;
        int comparacoes = 0;
        boolean encontrado = false;

        while (inicio <= fim) {
            comparacoes++;
            int meio = inicio + (fim - inicio) / 2;
            
            if (array[meio] == valorBusca) {
                System.out.println("Início=" + inicio + ", Fim=" + fim + ", Meio=" + meio + ", Valor=" + array[meio] + " ✓");
                System.out.println("Valor encontrado na posição " + meio);
                encontrado = true;
                break;
            } else if (array[meio] < valorBusca) {
                System.out.println("Início=" + inicio + ", Fim=" + fim + ", Meio=" + meio + ", Valor=" + array[meio] + " (menor)");
                inicio = meio + 1;
            } else {
                System.out.println("Início=" + inicio + ", Fim=" + fim + ", Meio=" + meio + ", Valor=" + array[meio] + " (maior)");
                fim = meio - 1;
            }
        }

        if (!encontrado) {
            System.out.println("Valor não encontrado no array.");
        }
        
        System.out.println("Comparações realizadas: " + comparacoes);
        scanner.close();
    }
}