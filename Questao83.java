import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class Questao83 {
    public static void main(String[] args) {
        String texto = "A programação em Java é muito interessante!";
        
        int totalChars = texto.length();
        int qtdLetras = 0, qtdNumeros = 0, qtdEspacos = 0, qtdPontuacao = 0;
        Map<Character, Integer> frequenciaLetras = new HashMap<>();

        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c)) {
                qtdLetras++;
                char letraMin = Character.toLowerCase(c);
                frequenciaLetras.put(letraMin, frequenciaLetras.getOrDefault(letraMin, 0) + 1);
            } else if (Character.isDigit(c)) {
                qtdNumeros++;
            } else if (Character.isWhitespace(c)) {
                qtdEspacos++;
            } else {
                qtdPontuacao++; 
            }
        }

        System.out.println("=== RELATÓRIO DE ANÁLISE DE TEXTO ===");
        System.out.println("Texto: \"" + texto + "\"\n");
        
        System.out.println("Estatísticas Gerais (Total: " + totalChars + " caracteres):");
        System.out.printf("- Letras: %d (%.2f%%)\n", qtdLetras, (qtdLetras * 100.0 / totalChars));
        System.out.printf("- Números: %d (%.2f%%)\n", qtdNumeros, (qtdNumeros * 100.0 / totalChars));
        System.out.printf("- Espaços: %d (%.2f%%)\n", qtdEspacos, (qtdEspacos * 100.0 / totalChars));
        System.out.printf("- Pontuação/Símbolos: %d (%.2f%%)\n\n", qtdPontuacao, (qtdPontuacao * 100.0 / totalChars));

        System.out.println("Frequência de Letras (Top 5):");
        
        List<Map.Entry<Character, Integer>> listaOrdenada = new ArrayList<>(frequenciaLetras.entrySet());
        listaOrdenada.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        int limite = Math.min(5, listaOrdenada.size());
        for (int i = 0; i < limite; i++) {
            Map.Entry<Character, Integer> entrada = listaOrdenada.get(i);
            System.out.printf("%dº - '%c': %d ocorrências\n", (i + 1), entrada.getKey(), entrada.getValue());
        }
    }
}