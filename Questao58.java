import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Questao58 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>(Arrays.asList("Java", "Python", "Java", "C++", "Java"));
        ArrayList<Integer> posicoes = new ArrayList<>();
        
        System.out.println("Lista: " + lista);
        System.out.print("Digite o elemento a buscar: ");
        String busca = scanner.nextLine();
        
        System.out.println("\nBuscando \"" + busca + "\" na lista...");
        
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).equals(busca)) {
                posicoes.add(i);
            }
        }
        
        if (posicoes.isEmpty()) {
            System.out.println("Elemento não encontrado");
        } else {
            System.out.print("Elemento encontrado nas posições: ");
            for (int i = 0; i < posicoes.size(); i++) {
                System.out.print(posicoes.get(i));
                if (i < posicoes.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("\nTotal de ocorrências: " + posicoes.size());
        }
        scanner.close();
    }
}