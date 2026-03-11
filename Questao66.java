public class Questao66 {
    public static void main(String[] args) {
        int[][] matriz = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        System.out.println("Matriz 4x4:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%2d ", matriz[i][j]);
            }
            System.out.println();
        }

        int soma = 0;
        StringBuilder calculo = new StringBuilder("\nDiagonal principal: ");

        for (int i = 0; i < matriz.length; i++) {
            soma += matriz[i][i];
            calculo.append(matriz[i][i]);
            if (i < matriz.length - 1) {
                calculo.append(" + ");
            } else {
                calculo.append(" = ").append(soma);
            }
        }

        System.out.println(calculo.toString());
    }
}