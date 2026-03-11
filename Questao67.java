public class Questao67 {
    public static void main(String[] args) {
        int[][] original = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int linhasOrig = original.length;
        int colunasOrig = original[0].length;
        
        int[][] transposta = new int[colunasOrig][linhasOrig];

        System.out.println("Matriz original (2x3):");
        for (int i = 0; i < linhasOrig; i++) {
            for (int j = 0; j < colunasOrig; j++) {
                System.out.print(original[i][j] + " ");

                transposta[j][i] = original[i][j];
            }
            System.out.println();
        }

        System.out.println("\nMatriz transposta (3x2):");
        for (int i = 0; i < transposta.length; i++) {
            for (int j = 0; j < transposta[i].length; j++) {
                System.out.print(transposta[i][j] + " ");
            }
            System.out.println();
        }
    }
}