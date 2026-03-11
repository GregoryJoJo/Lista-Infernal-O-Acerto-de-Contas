import java.util.Arrays;

public class Questao51 {
    public static void main(String[] args) {
        int[] original = {1, 3, 2, 3, 4, 2, 5, 1};
        int[] arrayTemporario = new int[original.length];
        int contadorUnicos = 0;
        int duplicatas = 0;

        System.out.println("Array original: " + Arrays.toString(original));
        System.out.println("Removendo duplicatas...");

        for (int i = 0; i < original.length; i++) {
            boolean repetido = false;
            
            for (int j = 0; j < contadorUnicos; j++) {
                if (original[i] == arrayTemporario[j]) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {
                arrayTemporario[contadorUnicos] = original[i];
                contadorUnicos++;
            } else {
                duplicatas++;
            }
        }

        int[] arraySemDuplicatas = Arrays.copyOf(arrayTemporario, contadorUnicos);

        System.out.println("Array sem duplicatas: " + Arrays.toString(arraySemDuplicatas));
        System.out.println("Elementos removidos: " + duplicatas + " duplicatas");
    }
}