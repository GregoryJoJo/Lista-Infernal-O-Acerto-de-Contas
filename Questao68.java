public class Questao68 {
    public static void main(String[] args) {
        int[][] matriz = {
            {1, 2, 3},
            {2, 5, 4},
            {3, 4, 6}
        };

        System.out.println("Matriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nVerificando simetria...");
        
        boolean ehQuadrada = true;
        for (int i = 0; i < matriz.length; i++) {
            if (matriz.length != matriz[i].length) {
                ehQuadrada = false;
                break;
            }
        }

        if (!ehQuadrada) {
            System.out.println("Matriz deve ser quadrada");
        } else {
            boolean simetrica = true;
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    if (matriz[i][j] != matriz[j][i]) {
                        simetrica = false;
                        break;
                    }
                }
            }
            if (simetrica) {
                System.out.println("A matriz É simétrica!");
            } else {
                System.out.println("A matriz NÃO é simétrica!");
            }
        }
    }
}