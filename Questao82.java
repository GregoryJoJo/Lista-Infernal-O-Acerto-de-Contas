import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;

public class Questao82 {
    public static void main(String[] args) {
        String texto = "Olá,mundo!Como;você:está?Bem...";
        
        System.out.println("Texto: \"" + texto + "\"\n");
        
        String caracteresSeparadores = texto.replaceAll("[a-zA-ZÀ-ÿ]", "");
        List<Character> separadoresUnicos = new ArrayList<>();
        for (char c : caracteresSeparadores.toCharArray()) {
            if (!separadoresUnicos.contains(c) && !Character.isWhitespace(c)) {
                separadoresUnicos.add(c);
            }
        }
        
        System.out.print("Separadores encontrados: ");
        for (char c : separadoresUnicos) {
            System.out.print(c + " ");
        }
        System.out.println("\n");
        
        Pattern pattern = Pattern.compile("[a-zA-ZÀ-ÿ]+");
        Matcher matcher = pattern.matcher(texto);
        
        System.out.println("Palavras extraídas:");
        int contagem = 0;
        while (matcher.find()) {
            contagem++;
            System.out.println(contagem + ". \"" + matcher.group() + "\"");
        }
        
        System.out.println("\nTotal de palavras: " + contagem);
    }
}