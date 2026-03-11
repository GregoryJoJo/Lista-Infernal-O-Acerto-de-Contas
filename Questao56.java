import java.util.ArrayList;
import java.util.Arrays;

public class Questao56 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>(Arrays.asList(15, 23, 8, 42, 17, 31));
        
        System.out.println("Lista de números: " + numeros);
        System.out.println("Calculando soma...");
        
        int soma = 0;
        StringBuilder calculo = new StringBuilder();
        
        for (Integer num : numeros) {
            soma += num;
            calculo.append(num).append(" + ");
        }
        
        calculo.setLength(calculo.length() - 3);
        calculo.append(" = ").append(soma);
        
        System.out.println(calculo.toString());
        System.out.println("Soma total: " + soma);
    }
}