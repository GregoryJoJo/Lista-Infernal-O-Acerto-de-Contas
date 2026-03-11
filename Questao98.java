import java.util.Scanner;

public class Questao98 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite a nota (0-100): ");
        int nota = scanner.nextInt();
        
        if (nota < 0 || nota > 100) {
            System.out.println("Nota inválida! A nota deve estar entre 0 e 100.");
            scanner.close(); 
            return;
        }

        System.out.println("\n=== CONVERSOR DE NOTAS ===\n");
        System.out.println("Nota inserida: " + nota + "\n");
        
        String conceito = "";
        String status = "";
        String observacao = "";
        String faixa = "";

        int dezena = nota / 10;

        switch (dezena) {
            case 10:
            case 9:
                faixa = "90-100"; conceito = "A"; status = "Aprovado"; observacao = "Excelente"; break;
            case 8:
                faixa = "80-89"; conceito = "B"; status = "Aprovado"; observacao = "Bom desempenho"; break;
            case 7:
                faixa = "70-79"; conceito = "C"; status = "Aprovado"; observacao = "Regular"; break;
            case 6:
                faixa = "60-69"; conceito = "D"; status = "Recuperação"; observacao = "Insuficiente"; break;
            default:
                faixa = "0-59"; conceito = "F"; status = "Reprovado"; observacao = "Necessita muito estudo"; break;
        }

        System.out.println("Análise:");
        System.out.println("Faixa: " + faixa);
        System.out.println("Conceito: " + conceito);
        System.out.println("Status: " + status);
        System.out.println("Observação: " + observacao + "\n");

        System.out.println("Distribuição de conceitos:");
        System.out.println("A (90-100): Excelente");
        System.out.println("B (80-89): Bom");
        System.out.println("C (70-79): Regular");
        System.out.println("D (60-69): Insuficiente");
        System.out.println("F (0-59): Reprovado");

        scanner.close();
    }
}