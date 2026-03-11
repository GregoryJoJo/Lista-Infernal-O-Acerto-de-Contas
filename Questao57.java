import java.util.ArrayList;
import java.util.Scanner;

public class Questao57 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tarefas = new ArrayList<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== SISTEMA DE TAREFAS ===");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Remover tarefa");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            if (opcao == 1) {
                System.out.print("Digite a tarefa: ");
                String novaTarefa = scanner.nextLine();
                tarefas.add(novaTarefa);
                System.out.println("Tarefa adicionada com sucesso!");
            } else if (opcao == 2) {
                System.out.println("=== SUAS TAREFAS ===");
                if (tarefas.isEmpty()) {
                    System.out.println("Nenhuma tarefa cadastrada.");
                } else {
                    int cont = 1;
                    for (String t : tarefas) {
                        System.out.println(cont + ". " + t);
                        cont++;
                    }
                }
                System.out.println("Total: " + tarefas.size() + " tarefa(s)");
            } else if (opcao == 3) {
                System.out.print("Digite o número da tarefa a remover: ");
                int indice = scanner.nextInt();
                if (indice > 0 && indice <= tarefas.size()) {
                    tarefas.remove(indice - 1);
                    System.out.println("Tarefa removida com sucesso!");
                } else {
                    System.out.println("Número de tarefa inválido.");
                }
            } else if (opcao == 0) {
                System.out.println("Saindo do sistema...");
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        }
        scanner.close();
    }
}