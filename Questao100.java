import java.util.Scanner;

public class Questao100 {
    
    enum EstadoSemaforo {
        VERDE(30), 
        AMARELO(5), 
        VERMELHO(25), 
        PISCA_AMARELO(0);

        private int tempoPadrao;

        EstadoSemaforo(int tempoPadrao) {
            this.tempoPadrao = tempoPadrao;
        }

        public int getTempoPadrao() {
            return tempoPadrao;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EstadoSemaforo estadoAtual = EstadoSemaforo.VERDE;
        int tempoRestante = estadoAtual.getTempoPadrao();
        int ciclo = 1;
        
        System.out.println("=== SEMÁFORO INTELIGENTE ===");
        System.out.println("Estado inicial: " + estadoAtual);
        System.out.println("Tempo restante: " + tempoRestante + " segundos\n");
        System.out.println("Comandos: PROXIMO, MANUTENCAO, NORMAL, STATUS, SAIR");

        while (true) {
            System.out.print("\n> ");
            String comando = scanner.nextLine().toUpperCase();

            if (comando.equals("SAIR")) {
                break;
            }

            switch (comando) {
                case "PROXIMO":
                    if (estadoAtual == EstadoSemaforo.VERDE) {
                        System.out.println("VERDE → AMARELO");
                        estadoAtual = EstadoSemaforo.AMARELO;
                    } else if (estadoAtual == EstadoSemaforo.AMARELO) {
                        System.out.println("AMARELO → VERMELHO");
                        estadoAtual = EstadoSemaforo.VERMELHO;
                    } else if (estadoAtual == EstadoSemaforo.VERMELHO) {
                        System.out.println("VERMELHO → VERDE");
                        estadoAtual = EstadoSemaforo.VERDE;
                        ciclo++;
                    } else {
                        System.out.println("Comando inválido no modo de manutenção.");
                        continue;
                    }
                    tempoRestante = estadoAtual.getTempoPadrao();
                    System.out.println("Estado atual: " + estadoAtual + " (" + tempoRestante + " segundos)");
                    break;

                case "MANUTENCAO":
                    if (estadoAtual != EstadoSemaforo.PISCA_AMARELO) {
                        System.out.println(estadoAtual + " → PISCA_AMARELO");
                        estadoAtual = EstadoSemaforo.PISCA_AMARELO;
                        tempoRestante = 0;
                        System.out.println("Estado atual: PISCA_AMARELO (modo manutenção)");
                    } else {
                        System.out.println("O sistema já está em manutenção.");
                    }
                    break;

                case "NORMAL":
                    if (estadoAtual == EstadoSemaforo.PISCA_AMARELO) {
                        System.out.println("PISCA_AMARELO → VERDE");
                        estadoAtual = EstadoSemaforo.VERDE;
                        tempoRestante = estadoAtual.getTempoPadrao();
                        System.out.println("Estado atual: VERDE (" + tempoRestante + " segundos)");
                        System.out.println("Sistema retomou operação normal");
                    } else {
                        System.out.println("O sistema já está operando normalmente.");
                    }
                    break;

                case "STATUS":
                    System.out.println("Estado: " + estadoAtual);
                    
                    if (estadoAtual == EstadoSemaforo.PISCA_AMARELO) {
                        System.out.println("Modo: MANUTENÇÃO");
                    } else {
                        if (tempoRestante > 3) tempoRestante -= 3; 
                        
                        System.out.println("Tempo restante: " + tempoRestante + " segundos");
                        
                        EstadoSemaforo proximo;
                        if (estadoAtual == EstadoSemaforo.VERDE) proximo = EstadoSemaforo.AMARELO;
                        else if (estadoAtual == EstadoSemaforo.AMARELO) proximo = EstadoSemaforo.VERMELHO;
                        else proximo = EstadoSemaforo.VERDE;
                        
                        System.out.println("Próximo estado: " + proximo);
                        System.out.println("Modo: NORMAL");
                        System.out.println("Ciclo atual: " + ciclo);
                    }
                    break;

                default:
                    System.out.println("Comando desconhecido.");
                    break;
            }
        }
        
        scanner.close();
    }
}