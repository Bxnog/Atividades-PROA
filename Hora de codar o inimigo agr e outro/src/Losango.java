import java.util.Scanner;

public class Losango {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Diagonal maior: ");
        double maior = input.nextDouble();
        System.out.print("Diagonal menor: ");
        double menor = input.nextDouble();
        System.out.println("Área: " + (maior * menor / 2));
    }
}
