import java.util.ArrayList;
import java.util.Scanner;

public class Questao55 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> ninjas = new ArrayList<>();
        
        ninjas.add("Naruto");
        ninjas.add("Sasuke");
        ninjas.add("Sakura");
        ninjas.add("Hinata");

        System.out.println("Lista original: " + ninjas);
        
        System.out.print("Digite o nome do ninja a remover: ");
        String ninjaRemover = scanner.nextLine();
        
        System.out.println("Removendo: " + ninjaRemover);
        
        boolean sucesso = ninjas.remove(ninjaRemover);

        if (sucesso) {
            System.out.println("Lista atualizada: " + ninjas);
            System.out.println(ninjaRemover + " foi removido com sucesso!");
        } else {
            System.out.println("Lista atualizada: " + ninjas);
            System.out.println("Ninja não encontrado");
        }
        
        scanner.close();
    }
}