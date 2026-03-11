import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Questao59 {
    public static void main(String[] args) {
        ArrayList<Integer> original = new ArrayList<>(Arrays.asList(45, 23, 67, 12, 89, 34));
        
        ArrayList<Integer> crescente = new ArrayList<>(original);
        ArrayList<Integer> decrescente = new ArrayList<>(original);
        
        Collections.sort(crescente);
        Collections.sort(decrescente, Collections.reverseOrder());
        
        System.out.println("Lista original: " + original + "\n");
        System.out.println("Ordem crescente: " + crescente);
        System.out.println("Ordem decrescente: " + decrescente);
    }
}