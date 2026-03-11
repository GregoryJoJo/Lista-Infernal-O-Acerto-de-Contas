import java.util.Scanner;

public class Questao94 {
    public static final double METROS_PARA_PES = 3.28084;
    public static final double CELSIUS_FAHRENHEIT_MULT = 1.8;
    public static final double CELSIUS_FAHRENHEIT_ADD = 32.0;
    public static final double KM_PARA_MILHAS = 0.621371;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite metros: ");
        double metros = scanner.nextDouble();
        
        System.out.print("Digite celsius: ");
        double celsius = scanner.nextDouble();
        
        System.out.print("Digite quilômetros: ");
        double km = scanner.nextDouble();

        System.out.println("\n=== CONVERSOR DE UNIDADES ===\n");
        System.out.println("Conversões realizadas:");
        System.out.printf("%.1f metros = %.2f pés\n", metros, metrosParaPes(metros));
        System.out.printf("%.1f°C = %.1f°F\n", celsius, celsiusParaFahrenheit(celsius));
        System.out.printf("%.1f km = %.2f milhas\n", km, kmParaMilhas(km));

        System.out.println("\nFatores utilizados:");
        System.out.println("METROS_PARA_PES = " + METROS_PARA_PES);
        System.out.println("CELSIUS_FAHRENHEIT_MULT = " + CELSIUS_FAHRENHEIT_MULT);
        System.out.println("CELSIUS_FAHRENHEIT_ADD = " + (int)CELSIUS_FAHRENHEIT_ADD);
        System.out.println("KM_PARA_MILHAS = " + KM_PARA_MILHAS);
        
        scanner.close();
    }

    private static double metrosParaPes(double metros) {
        return metros * METROS_PARA_PES;
    }

    private static double celsiusParaFahrenheit(double celsius) {
        return (celsius * CELSIUS_FAHRENHEIT_MULT) + CELSIUS_FAHRENHEIT_ADD;
    }

    private static double kmParaMilhas(double km) {
        return km * KM_PARA_MILHAS;
    }
}