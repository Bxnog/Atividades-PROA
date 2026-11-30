import java.util.Scanner;

public class PositivoNegativo {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um valor: ");
        double valor = input.nextDouble();
        if (valor > 0) System.out.println("Positivo");
        else if (valor < 0) System.out.println("Negativo");
        else System.out.println("Neutro");
    }
}
