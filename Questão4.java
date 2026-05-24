
import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada 
        System.out.print("Digite a temperatura em Fahrenheit: ");
        double fahrenheit = scanner.nextDouble();

        // Processo
        double celsius = (fahrenheit - 32) * 5 / 9;

        // Saída
        System.out.println("Temperatura em Celsius: " + celsius);

        scanner.close();
    }
}