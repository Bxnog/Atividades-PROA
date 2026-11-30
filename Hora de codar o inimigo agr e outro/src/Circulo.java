import java.util.Scanner;

public class Circulo {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Raio do círculo: ");
        double raio = input.nextDouble();
        System.out.println("Área: " + (Math.PI * raio * raio));
    }
}
