import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

public class Questao71 {
    public static void main(String[] args) {
        int[][] matriz = {
            {1, 2, 3, 2},
            {4, 2, 1, 3},
            {2, 4, 2, 1}
        };

        Map<Integer, Integer> frequencias = new HashMap<>();

        System.out.println("Matriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
                int num = matriz[i][j];
                frequencias.put(num, frequencias.getOrDefault(num, 0) + 1);
            }
            System.out.println();
        }

        System.out.println("\nContagem de frequências:");
        int maiorFrequencia = 0;
        
        for (Map.Entry<Integer, Integer> entrada : frequencias.entrySet()) {
            System.out.println(entrada.getKey() + ": " + entrada.getValue() + " vezes");
            if (entrada.getValue() > maiorFrequencia) {
                maiorFrequencia = entrada.getValue();
            }
        }

        ArrayList<Integer> maisFrequentes = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entrada : frequencias.entrySet()) {
            if (entrada.getValue() == maiorFrequencia) {
                maisFrequentes.add(entrada.getKey());
            }
        }

        System.out.println();
        for (int num : maisFrequentes) {
            System.out.println("Elemento mais frequente: " + num + " (aparece " + maiorFrequencia + " vezes)");
        }
    }
}