import java.util.Scanner;

public class Questao91 {
    private static int totalOperacoes = 0;
    private static int vezesSoma = 0;
    private static int divPorZeroEvitada = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        String continuar;

        System.out.println("=== CALCULADORA MODULAR ===");

        do {
            System.out.println("\n1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Potência");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();

            if (opcao >= 1 && opcao <= 5) {
                System.out.print("Primeiro número: ");
                double n1 = scanner.nextDouble();
                System.out.print("Segundo número: ");
                double n2 = scanner.nextDouble();
                System.out.println();

                executarOperacao(opcao, n1, n2);
                totalOperacoes++;

                System.out.print("\nDeseja fazer outra operação? (s/n): ");
                continuar = scanner.next();
            } else if (opcao == 0) {
                continuar = "n";
            } else {
                System.out.println("Opção inválida!");
                continuar = "s";
            }

        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("Calculadora encerrada!\n");
        System.out.println("Estatísticas da sessão:");
        System.out.println("- Operações realizadas: " + totalOperacoes);
        System.out.println("- Soma: " + vezesSoma + " vez(es)");
        System.out.println("- Divisão por zero evitada: " + divPorZeroEvitada + " vez(es)");
        
        scanner.close();
    }

    private static void executarOperacao(int opcao, double n1, double n2) {
        switch (opcao) {
            case 1:
                System.out.println(n1 + " + " + n2 + " = " + somar(n1, n2));
                vezesSoma++;
                break;
            case 2:
                System.out.println(n1 + " - " + n2 + " = " + subtrair(n1, n2));
                break;
            case 3:
                System.out.println(n1 + " × " + n2 + " = " + multiplicar(n1, n2));
                break;
            case 4:
                dividir(n1, n2);
                break;
            case 5:
                System.out.println(n1 + " ^ " + n2 + " = " + potencia(n1, n2));
                break;
        }
    }

    private static double somar(double a, double b) { return a + b; }
    private static double subtrair(double a, double b) { return a - b; }
    private static double multiplicar(double a, double b) { return a * b; }
    
    private static void dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Erro: Divisão por zero não permitida!");
            divPorZeroEvitada++;
            totalOperacoes--; 
        } else {
            System.out.println(a + " ÷ " + b + " = " + (a / b));
        }
    }
    
    private static double potencia(double a, double b) { return Math.pow(a, b); }
}