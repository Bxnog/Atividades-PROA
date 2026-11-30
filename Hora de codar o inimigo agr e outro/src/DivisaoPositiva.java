import java.util.Scanner;

public class DivisaoPositiva {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Primeiro valor: ");
        double primeiro = input.nextDouble();
        double segundo;
        do {
            System.out.print("Segundo valor (maior que zero): ");
            segundo = input.nextDouble();
        } while (segundo <= 0);
        System.out.println("Resultado da divisão: " + (primeiro / segundo));
    }
}
