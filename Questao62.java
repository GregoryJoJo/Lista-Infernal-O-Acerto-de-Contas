import java.util.ArrayList;
import java.util.Scanner;

public class Questao62 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> votos = new ArrayList<>();
        int votoSelecionado = -1;

        System.out.println("=== SISTEMA DE VOTAÇÃO ===");
        System.out.println("Candidatos:\n1 - João\n2 - Maria\n3 - Pedro\n0 - Encerrar votação\n");

        while (true) {
            System.out.print("Voto: ");
            votoSelecionado = scanner.nextInt();
            
            if (votoSelecionado == 0) {
                break;
            } else if (votoSelecionado >= 1 && votoSelecionado <= 3) {
                votos.add(votoSelecionado);
            } else {
                System.out.println("Voto inválido. Tente novamente.");
            }
        }

        int votosJoao = 0, votosMaria = 0, votosPedro = 0;
        for (int v : votos) {
            if (v == 1) votosJoao++;
            else if (v == 2) votosMaria++;
            else if (v == 3) votosPedro++;
        }

        int totalVotos = votos.size();
        System.out.println("\n=== RESULTADO DA VOTAÇÃO ===");
        
        if (totalVotos > 0) {
            System.out.printf("João: %d votos (%.2f%%)\n", votosJoao, (votosJoao * 100.0 / totalVotos));
            System.out.printf("Maria: %d votos (%.2f%%)\n", votosMaria, (votosMaria * 100.0 / totalVotos));
            System.out.printf("Pedro: %d votos (%.2f%%)\n", votosPedro, (votosPedro * 100.0 / totalVotos));
            
            System.out.println("\nTotal de votos: " + totalVotos);

            int maxVotos = Math.max(votosJoao, Math.max(votosMaria, votosPedro));
            ArrayList<String> vencedores = new ArrayList<>();
            
            if (votosJoao == maxVotos) vencedores.add("João");
            if (votosMaria == maxVotos) vencedores.add("Maria");
            if (votosPedro == maxVotos) vencedores.add("Pedro");

            if (vencedores.size() > 1) {
                System.out.println("Vencedor: Empate entre " + String.join(" e ", vencedores));
            } else {
                System.out.println("Vencedor: " + vencedores.get(0));
            }
        } else {
            System.out.println("Nenhum voto foi registrado.");
        }
        
        scanner.close();
    }
}