
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//Entrada

        double valor = sc.nextDouble();
        double taxa = sc.nextDouble();
        int tempo = sc.nextInt();
//Processo
        double prestacao = valor + (valor * (taxa / 100) * tempo);
//Saída
        System.out.println(prestacao);

        sc.close();
    }
}