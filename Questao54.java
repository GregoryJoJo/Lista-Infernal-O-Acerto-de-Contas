import java.util.ArrayList;

public class Questao54 {
    public static void main(String[] args) {
        ArrayList<String> ninjas = new ArrayList<>();
        
        ninjas.add("Naruto");
        ninjas.add("Sasuke");
        ninjas.add("Sakura");
        ninjas.add("Kakashi");
        ninjas.add("Hinata");

        System.out.println("=== LISTA DE NINJAS ===");
        
        int contador = 1;
        for (String ninja : ninjas) {
            System.out.println(contador + ". " + ninja);
            contador++;
        }

        System.out.println("\nTotal de ninjas: " + ninjas.size());
    }
}