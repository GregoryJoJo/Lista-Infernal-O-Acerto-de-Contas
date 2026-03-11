public class Questao77 {
    public static void main(String[] args) {
        String original = "Sasuke Uchiha";
        char[] caracteres = original.toCharArray();
        String invertida = "";
        
        for (int i = caracteres.length - 1; i >= 0; i--) {
            invertida += caracteres[i];
        }
        
        System.out.println("String original: \"" + original + "\"");
        System.out.println("String invertida: \"" + invertida + "\"\n");
        
        System.out.println("Processo:");

        int passosParaMostrar = Math.min(4, original.length());
        for (int i = 0; i < passosParaMostrar; i++) {
            System.out.println(original.charAt(i) + " → " + invertida.charAt(i));
        }
        System.out.println("...");
    }
}