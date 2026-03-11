public class Questao74 {
    public static void main(String[] args) {
        String texto = "O ninja nunca desiste.\nEle sempre encontra um caminho.";
        
        System.out.println("Texto:\n\"" + texto + "\"\n");
        
        int totalCaracteres = texto.length();
        
        int caracteresSemEspaco = texto.replaceAll("\\s+", "").length();
        
        String[] palavrasArray = texto.split("\\s+");
        int totalPalavras = palavrasArray.length;
        
        String[] linhasArray = texto.split("\n");
        int totalLinhas = linhasArray.length;
        
        System.out.println("Estatísticas:");
        System.out.println("Caracteres: " + totalCaracteres);
        System.out.println("Caracteres (sem espaços): " + caracteresSemEspaco);
        System.out.println("Palavras: " + totalPalavras);
        System.out.println("Linhas: " + totalLinhas);
    }
}