
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double valorHora = sc.nextDouble();
        int aulas = sc.nextInt();
        double inss = sc.nextDouble();

        double salarioBruto = valorHora * aulas;
        double desconto = salarioBruto * (inss / 100);
        double salarioLiquido = salarioBruto - desconto;

        System.out.println(salarioLiquido);

        sc.close();
    }
}