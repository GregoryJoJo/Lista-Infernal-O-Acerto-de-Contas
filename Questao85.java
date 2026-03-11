public class Questao85 {
    
    public static double calcularAreaCirculo(double raio) {
        if (raio < 0) {
            System.out.println("Erro: O raio não pode ser negativo.");
            return 0;
        }
        return Math.PI * Math.pow(raio, 2);
    }

    public static void main(String[] args) {
        double raio = 5.0;
        double area = calcularAreaCirculo(raio);

        System.out.println("=== CALCULADORA DE ÁREA DO CÍRCULO ===");
        System.out.println("Raio: " + raio);
        System.out.printf("Área: %.2f\n", area);
        System.out.println("Fórmula usada: π × r²");
    }
}