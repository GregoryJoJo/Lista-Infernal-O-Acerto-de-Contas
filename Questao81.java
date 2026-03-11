public class Questao81 {
    public static void main(String[] args) {
        String[] emails = {
            "naruto@konoha.com",
            "sasuke.uchiha@gmail",
            "@teste.com",
            "sakura@"
        };

        System.out.println("Validando emails:\n");

        for (int i = 0; i < emails.length; i++) {
            String email = emails[i];
            System.out.println((i + 1) + ". \"" + email + "\"");
            validarEmail(email);
            System.out.println();
        }
    }

    private static void validarEmail(String email) {
        int contagemArroba = 0;
        int posicaoArroba = -1;
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                contagemArroba++;
                posicaoArroba = i;
            }
        }
        
        boolean temUmArroba = contagemArroba == 1;
        System.out.println((temUmArroba ? "   ✓" : "   ✗") + " Tem exatamente 1 @");

        if (!temUmArroba) {
            System.out.println("   Resultado: Email INVÁLIDO");
            return;
        }

        String parteAntes = email.substring(0, posicaoArroba);
        String parteDepois = email.substring(posicaoArroba + 1);

        boolean temPontoApos = parteDepois.contains(".");
        System.out.println((temPontoApos ? "   ✓" : "   ✗") + " Tem pelo menos 1 ponto após @");

        boolean antesNaoVazia = !parteAntes.isEmpty();
        System.out.println((antesNaoVazia ? "   ✓" : "   ✗") + " Parte antes do @ não está vazia");

        boolean depoisNaoVazia = !parteDepois.isEmpty();
        System.out.println((depoisNaoVazia ? "   ✓" : "   ✗") + " Parte após @ não está vazia");

        if (temUmArroba && temPontoApos && antesNaoVazia && depoisNaoVazia) {
            System.out.println("   Resultado: Email VÁLIDO");
        } else {
            System.out.println("   Resultado: Email INVÁLIDO");
        }
    }
}