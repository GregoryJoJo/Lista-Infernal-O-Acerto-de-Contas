import java.text.Normalizer;

public class Questao80 {
    public static void main(String[] args) {
        String[] testes = {"arara", "A base do teto desaba", "Naruto"};
        
        for (int i = 0; i < testes.length; i++) {
            System.out.println("Teste " + (i + 1) + ": \"" + testes[i] + "\"");
            
            String limpo = sanitizarString(testes[i]);
            System.out.println("Limpo: \"" + limpo + "\"");
            
            String invertido = new StringBuilder(limpo).reverse().toString();
            System.out.println("Invertido: \"" + invertido + "\"");
            
            if (limpo.equals(invertido)) {
                System.out.println("Resultado: É palíndromo ✓\n");
            } else {
                System.out.println("Resultado: NÃO é palíndromo ✗\n");
            }
        }
    }
    
    private static String sanitizarString(String texto) {

        String textoSemAcentos = Normalizer.normalize(texto, Normalizer.Form.NFD)
                                           .replaceAll("\\p{M}", "");
        
        return textoSemAcentos.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }
}