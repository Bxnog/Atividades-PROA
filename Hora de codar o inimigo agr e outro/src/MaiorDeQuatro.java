import java.util.Scanner;

public class MaiorDeQuatro {
    public void executar() {
        Scanner input = new Scanner(System.in);
        double maior = Double.NEGATIVE_INFINITY;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Digite o " + i + "º valor: ");
            maior = Math.max(maior, input.nextDouble());
        }
        System.out.println("Maior valor: " + maior);
    }
}
