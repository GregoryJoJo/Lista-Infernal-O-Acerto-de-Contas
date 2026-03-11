public class Questao87 {
    
    public static int maiorNumero(int a, int b) {
        return Math.max(a, b); 
    }

    public static void main(String[] args) {
        int[][] testes = {{5, 8}, {12, 7}, {15, 15}};
        
        System.out.println("Testando método maiorNumero():");
        
        for (int[] par : testes) {
            int a = par[0];
            int b = par[1];
            int maior = maiorNumero(a, b);
            
            System.out.print("Maior entre " + a + " e " + b + ": " + maior);
            if (a == b) {
                System.out.print(" (números iguais)");
            }
            System.out.println();
        }
    }
}