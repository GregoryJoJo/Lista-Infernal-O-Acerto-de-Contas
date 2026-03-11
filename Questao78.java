import java.util.Map;
import java.util.TreeMap;

public class Questao78 {
    public static void main(String[] args) {
        String texto = "Naruto Uzumaki";
        Map<Character, Integer> contagem = new TreeMap<>();
        int totalLetras = 0;
        
        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c)) {

                char letraMaiuscula = Character.toUpperCase(c);
                contagem.put(letraMaiuscula, contagem.getOrDefault(letraMaiuscula, 0) + 1);
                totalLetras++;
            }
        }
        
        System.out.println("Texto: \"" + texto + "\"\n");
        System.out.println("Contagem de letras (case-insensitive):");
        
        for (Map.Entry<Character, Integer> entrada : contagem.entrySet()) {
            String vezOuVezes = entrada.getValue() == 1 ? "vez" : "vezes";
            System.out.println(entrada.getKey() + ": " + entrada.getValue() + " " + vezOuVezes);
        }
        
        System.out.println("\nTotal de letras: " + totalLetras);
    }
}