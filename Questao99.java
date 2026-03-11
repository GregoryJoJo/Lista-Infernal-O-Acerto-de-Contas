import java.util.Scanner;

public class Questao99 {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== SISTEMA NINJA - MENU PRINCIPAL ===");
            System.out.println("1 - Gerenciar Ninjas");
            System.out.println("2 - Missões");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    menuGerenciarNinjas();
                    break;
                case 2:
                    menuMissoes();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void menuGerenciarNinjas() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR NINJAS ===");
            System.out.println("1 - Cadastrar Ninja");
            System.out.println("2 - Listar Ninjas");
            System.out.println("3 - Voltar ao Menu Principal");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n=== CADASTRAR NINJA ===");
                    System.out.println("Funcionalidade em desenvolvimento...");
                    System.out.println("Voltando ao menu anterior...");
                    break;
                case 2:
                    System.out.println("\n=== LISTAR NINJAS ===");
                    System.out.println("Nenhum ninja cadastrado.");
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 3);
    }

    private static void menuMissoes() {
        int opcao;
        do {
            System.out.println("\n=== MISSÕES ===");
            System.out.println("1 - Nova Missão");
            System.out.println("2 - Listar Missões");
            System.out.println("3 - Voltar ao Menu Principal");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();

            if (opcao == 1 || opcao == 2) {
                System.out.println("Funcionalidade em desenvolvimento...");
            }
        } while (opcao != 3);
    }
}