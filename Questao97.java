import java.util.Scanner;

public class Questao97 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE GERENCIAMENTO NINJA ===\n");
            System.out.println("1 - Cadastrar Ninja");
            System.out.println("2 - Listar Ninjas");
            System.out.println("3 - Buscar Ninja");
            System.out.println("4 - Atribuir Missão");
            System.out.println("5 - Relatórios");
            System.out.println("0 - Sair\n");
            
            System.out.print("Digite sua opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.println("\n=== CADASTRAR NOVO NINJA ===");
                    System.out.println("Nome: Naruto Uzumaki");
                    System.out.println("Idade: 17");
                    System.out.println("Rank: Genin");
                    System.out.println("Ninja cadastrado com sucesso!");
                    break;
                case 2:
                    System.out.println("\n=== LISTA DE NINJAS ===");
                    System.out.println("1. Naruto Uzumaki");
                    System.out.println("2. Sasuke Uchiha");
                    System.out.println("3. Sakura Haruno");
                    break;
                case 3:
                    System.out.println("\n=== BUSCAR NINJA ===");
                    System.out.println("Funcionalidade de busca em construção...");
                    break;
                case 4:
                case 5:
                    System.out.println("\nFuncionalidade em desenvolvimento...");
                    break;
                case 0:
                    System.out.println("\nEncerrando o sistema...");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
                    break;
            }

            if (opcao != 0) {
                System.out.println("\nPressione Enter para continuar...");
                scanner.nextLine();
            }

        } while (opcao != 0);

        scanner.close();
    }
}