import java.util.Scanner;

public class Triangulo {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Base do triângulo: ");
        double base = input.nextDouble();
        System.out.print("Altura do triângulo: ");
        double altura = input.nextDouble();
        System.out.println("Área: " + (base * altura / 2));
    }
}
