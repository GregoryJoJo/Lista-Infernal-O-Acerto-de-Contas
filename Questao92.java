public class Questao92 {
    public static void main(String[] args) {
        String[] cartoes = {"4532015112830366", "1234567890123456"};
        
        System.out.println("=== VALIDADOR DE CARTÃO DE CRÉDITO ===\n");
        
        for (String cartao : cartoes) {
            System.out.println("Testando: " + cartao);
            
            if (!validarComprimento(cartao)) {
                System.out.println("Comprimento: " + cartao.length() + " dígitos ✗");
                System.out.println("Resultado: CARTÃO INVÁLIDO\n");
                continue;
            }
            
            System.out.println("Tipo: " + identificarBandeira(cartao));
            System.out.println("Comprimento: " + cartao.length() + " dígitos ✓\n");
            
            calcularEExibirLuhn(cartao);
            System.out.println();
        }
    }

    private static boolean validarComprimento(String cartao) {
        return cartao.length() >= 13 && cartao.length() <= 19 && cartao.matches("\\d+");
    }

    private static String identificarBandeira(String cartao) {
        if (cartao.startsWith("4")) return "Visa (inicia com 4)";
        if (cartao.startsWith("5")) return "Mastercard (inicia com 5)";
        if (cartao.startsWith("34") || cartao.startsWith("37")) return "Amex (inicia com 34/37)";
        return "Desconhecido";
    }

    private static void calcularEExibirLuhn(String cartao) {
        System.out.println("Algoritmo de Luhn:");
        
        int somaImpares = 0;
        int somaPares = 0;
        int somaAjustes = 0;
        
        StringBuilder strImpares = new StringBuilder();
        StringBuilder strPares = new StringBuilder();
        
        boolean isPosicaoPar = false; 
        for (int i = cartao.length() - 1; i >= 0; i--) {
            int digito = Character.getNumericValue(cartao.charAt(i));
            
            if (!isPosicaoPar) {
                somaImpares += digito;
                strImpares.append(digito).append("+");
            } else {
                strPares.append("(").append(digito).append("×2) + ");
                int dobrado = digito * 2;
                somaPares += dobrado;
                
                if (dobrado > 9) {
                    somaAjustes += 9; 
                }
            }
            isPosicaoPar = !isPosicaoPar;
        }
        
        if (strImpares.length() > 0) strImpares.setLength(strImpares.length() - 1);
        if (strPares.length() > 0) strPares.setLength(strPares.length() - 3);
        
        System.out.println("Posições ímpares (direita para esquerda): " + strImpares);
        System.out.println("Posições pares dobradas: " + strPares);
        System.out.println("Soma total bruta: " + (somaPares + somaImpares));
        
        int valorAjustado = somaPares - somaAjustes;
        System.out.println("Ajustando dígitos > 9: " + somaPares + " - " + somaAjustes + " = " + valorAjustado);
        
        int somaFinal = somaImpares + valorAjustado;
        System.out.println("\nSoma total: " + somaImpares + " + " + valorAjustado + " = " + somaFinal);
        System.out.println(somaFinal + " % 10 = " + (somaFinal % 10) + (somaFinal % 10 == 0 ? " == 0" : " ≠ 0"));
        
        if (somaFinal % 10 == 0) {
            System.out.println("\nResultado: CARTÃO VÁLIDO");
        } else {
            System.out.println("\nResultado: CARTÃO INVÁLIDO");
        }
    }
}