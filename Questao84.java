import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Questao84 {
    private static final String MAIUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMEROS = "0123456789";
    private static final String SIMBOLOS = "!@#$%&*";
    private static final String TODOS_CARACTERES = MAIUSCULAS + MINUSCULAS + NUMEROS + SIMBOLOS;

    public static void main(String[] args) {
        System.out.println("=== GERADOR DE SENHAS ===\n");
        System.out.println("Critérios:");
        System.out.println("- Tamanho: 12 caracteres");
        System.out.println("- Mínimo 2 maiúsculas");
        System.out.println("- Mínimo 2 minúsculas");
        System.out.println("- Mínimo 2 números");
        System.out.println("- Mínimo 1 símbolo\n");

        String senhaGerada = "";
        boolean senhaValida = false;

        while (!senhaValida) {
            senhaGerada = gerarSenhaAleatoria(12);
            senhaValida = validarEImprimirResultado(senhaGerada);
        }
    }

    private static String gerarSenhaAleatoria(int tamanho) {
        Random random = new Random();
        StringBuilder senha = new StringBuilder(tamanho);
        for (int i = 0; i < tamanho; i++) {
            int index = random.nextInt(TODOS_CARACTERES.length());
            senha.append(TODOS_CARACTERES.charAt(index));
        }
        return senha.toString();
    }

    private static boolean validarEImprimirResultado(String senha) {
        List<Character> letrasMaiusculas = new ArrayList<>();
        List<Character> letrasMinusculas = new ArrayList<>();
        List<Character> numeros = new ArrayList<>();
        List<Character> simbolos = new ArrayList<>();

        for (char c : senha.toCharArray()) {
            if (Character.isUpperCase(c)) letrasMaiusculas.add(c);
            else if (Character.isLowerCase(c)) letrasMinusculas.add(c);
            else if (Character.isDigit(c)) numeros.add(c);
            else simbolos.add(c);
        }

        boolean tamanhoOk = senha.length() == 12;
        boolean maiusculasOk = letrasMaiusculas.size() >= 2;
        boolean minusculasOk = letrasMinusculas.size() >= 2;
        boolean numerosOk = numeros.size() >= 2;
        boolean simbolosOk = simbolos.size() >= 1;

        if (tamanhoOk && maiusculasOk && minusculasOk && numerosOk && simbolosOk) {
            System.out.println("Senha gerada: \"" + senha + "\"\n");
            System.out.println("Validação:");
            System.out.println("✓ Tamanho: 12 caracteres");
            System.out.println("✓ Maiúsculas: " + letrasMaiusculas.size() + " (" + formatarLista(letrasMaiusculas) + ")");
            System.out.println("✓ Minúsculas: " + letrasMinusculas.size() + " (" + formatarLista(letrasMinusculas) + ")");
            System.out.println("✓ Números: " + numeros.size() + " (" + formatarLista(numeros) + ")");
            System.out.println("✓ Símbolos: " + simbolos.size() + " (" + formatarLista(simbolos) + ")\n");
            System.out.println("Senha VÁLIDA e segura!");
            return true;
        }
        return false;
    }

    private static String formatarLista(List<Character> lista) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lista.size(); i++) {
            sb.append(lista.get(i));
            if (i < lista.size() - 1) sb.append(", ");
        }
        return sb.toString();
    }
}