import java.util.Scanner;

public class Quadrado {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Lado do quadrado: ");
        double lado = input.nextDouble();
        System.out.println("Área: " + (lado * lado));
    }
}
