public class Questao76 {
    public static void main(String[] args) {
        String texto = "Konoha é a vila oculta da folha";
        String[] buscas = {"vila", "ninja", "folha"};
        
        System.out.println("Texto: \"" + texto + "\"\n");
        System.out.println("Verificando substrings:");
        
        String textoMinusculo = texto.toLowerCase();
        int encontradas = 0;
        
        for (String palavra : buscas) {
            if (textoMinusculo.contains(palavra.toLowerCase())) {
                System.out.println("✓ \"" + palavra + "\" - Encontrada");
                encontradas++;
            } else {
                System.out.println("✗ \"" + palavra + "\" - Não encontrada");
            }
        }
        
        System.out.println("\nResumo: " + encontradas + " de " + buscas.length + " substrings encontradas");
    }
}