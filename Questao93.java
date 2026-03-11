public class Questao93 {
    public static final double PI = 3.14159;
    public static final long VELOCIDADE_LUZ = 299792458; 
    public static final double GRAVIDADE_TERRA = 9.81;   

    public static void main(String[] args) {
        System.out.println("=== CONSTANTES UNIVERSAIS ===\n");
        System.out.println("Constantes declaradas:");
        System.out.println("PI = " + PI);
        System.out.println("VELOCIDADE_LUZ = " + VELOCIDADE_LUZ + " m/s");
        System.out.println("GRAVIDADE_TERRA = " + GRAVIDADE_TERRA + " m/s²\n");

        System.out.println("Exemplos de uso:\n");

        calcularAreaCirculo(5.0);
        calcularTempoLuzTerraLua(384400); 
        calcularQuedaLivre(5.0); 
    }

    private static void calcularAreaCirculo(double raio) {
        double area = PI * Math.pow(raio, 2);
        System.out.printf("Área círculo (raio=%.0f): π × %.0f² = %.2f m²\n", raio, raio, area);
    }

    private static void calcularTempoLuzTerraLua(long distanciaKm) {
        long distanciaMetros = distanciaKm * 1000;
        double tempo = (double) distanciaMetros / VELOCIDADE_LUZ;
        System.out.printf("Tempo luz Terra-Lua: %d km ÷ %d m/s = %.2f segundos\n", distanciaKm, VELOCIDADE_LUZ, tempo);
    }

    private static void calcularQuedaLivre(double segundos) {
        double distancia = 0.5 * GRAVIDADE_TERRA * Math.pow(segundos, 2);
        System.out.printf("Queda livre (%.0fs): ½ × %.2f × %.0f² = %.2f metros\n", segundos, GRAVIDADE_TERRA, segundos, distancia);
    }
}