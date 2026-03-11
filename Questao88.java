public class Questao88 {

    public static double calcularArea(double raio) {
        return Math.PI * raio * raio;
    }

    public static double calcularArea(double base, double altura) {
        return base * altura;
    }

    public static double calcularAreaTriangulo(double base, double altura) {
        return (base * altura) / 2.0;
    }

    public static void main(String[] args) {
        double raio = 3.0;
        double baseRet = 4.0, altRet = 6.0;
        double baseTri = 5.0, altTri = 8.0;

        System.out.println("=== CALCULADORA DE ÁREAS (SOBRECARGA) ===\n");
        
        System.out.printf("Área do círculo (raio=3): %.2f\n", calcularArea(raio));
        System.out.printf("Área do retângulo (4x6): %.2f\n", calcularArea(baseRet, altRet));
        System.out.printf("Área do triângulo (base=5, altura=8): %.2f\n", calcularAreaTriangulo(baseTri, altTri));

        System.out.println("\nDemonstração de sobrecarga:");
        System.out.printf("calcularArea(3.0) → %.2f\n", calcularArea(raio));
        System.out.printf("calcularArea(4.0, 6.0) → %.2f\n", calcularArea(baseRet, altRet));
        System.out.printf("calcularAreaTriangulo(5.0, 8.0) → %.2f\n", calcularAreaTriangulo(baseTri, altTri));
    }
}