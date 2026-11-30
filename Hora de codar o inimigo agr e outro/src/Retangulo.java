import java.util.Scanner;

public class Retangulo {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Base do retângulo: ");
        double base = input.nextDouble();
        System.out.print("Altura do retângulo: ");
        double altura = input.nextDouble();
        System.out.println("Área: " + (base * altura));
    }
}
