import java.util.Scanner;

public class MediaDez {
    public void executar() {
        Scanner input = new Scanner(System.in);
        double soma = 0;
        System.out.println("Digite 10 valores:");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + "º valor: ");
            double valor = input.nextDouble();
            soma += valor;
            System.out.println("Valor informado: " + valor);
        }
        System.out.println("Média: " + (soma / 10));
    }
}
