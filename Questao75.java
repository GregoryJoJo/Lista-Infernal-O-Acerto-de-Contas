public class Questao75 {
    public static void main(String[] args) {
        String texto = "naruto UZUMAKI";
        
        String maiuscula = texto.toUpperCase();
        String minuscula = texto.toLowerCase();
        
        String[] palavras = texto.split(" ");
        StringBuilder capitalizada = new StringBuilder();
        
        for (String palavra : palavras) {
            if (palavra.length() > 0) {
                String primeiraLetra = palavra.substring(0, 1).toUpperCase();
                String restoDaPalavra = palavra.substring(1).toLowerCase();
                capitalizada.append(primeiraLetra).append(restoDaPalavra).append(" ");
            }
        }
        
        String resultadoCapitalizado = capitalizada.toString().trim();

        System.out.println("Texto original: \"" + texto + "\"");
        System.out.println("Maiúscula: \"" + maiuscula + "\"");
        System.out.println("Minúscula: \"" + minuscula + "\"");
        System.out.println("Capitalizada: \"" + resultadoCapitalizado + "\"");
    }
}