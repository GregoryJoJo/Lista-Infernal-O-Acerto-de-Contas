import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Questao61 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>(Arrays.asList(12, 7, 18, 23, 4, 15, 30, 9, 6));
        ArrayList<Integer> removidos = new ArrayList<>();

        System.out.println("Lista original: " + numeros);
        System.out.println("\nRemovendo números pares...");

        Iterator<Integer> iterator = numeros.iterator();
        while (iterator.hasNext()) {
            int numero = iterator.next();
            if (numero % 2 == 0) {
                removidos.add(numero);
                iterator.remove(); 
            }
        }

        System.out.print("Números removidos: ");
        for (int i = 0; i < removidos.size(); i++) {
            System.out.print(removidos.get(i));
            if (i < removidos.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        System.out.println("\nLista final: " + numeros);
        System.out.println("Elementos removidos: " + removidos.size());
    }
}