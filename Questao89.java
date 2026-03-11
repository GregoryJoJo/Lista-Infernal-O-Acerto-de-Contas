import java.util.Arrays;

public class Questao89 {

    public static int[] ordenarArray(int[] array) {
        int n = array.length;
        int comparacoes = 0;
        int trocas = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                comparacoes++;
                if (array[j] > array[j + 1]) {

                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    trocas++;
                }
            }
        }
        
        System.out.println("\nMétodo utilizado: Bubble Sort");
        System.out.println("Comparações realizadas: " + comparacoes);
        System.out.println("Trocas realizadas: " + trocas); 
        
        return array;
    }

    public static void main(String[] args) {
        int[] original = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("Array original: " + Arrays.toString(original));
        System.out.println("Ordenando array...");
        
        int[] ordenado = ordenarArray(original.clone());  
        
        System.out.println("Array ordenado: " + Arrays.toString(ordenado));
    }
}