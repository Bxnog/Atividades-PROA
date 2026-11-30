import java.util.Scanner;

public class TrianguloValido {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Lado A: ");
        double a = input.nextDouble();
        System.out.print("Lado B: ");
        double b = input.nextDouble();
        System.out.print("Lado C: ");
        double c = input.nextDouble();
        if (a > 0 && b > 0 && c > 0 && a < b + c && b < a + c && c < a + b) {
            System.out.println("Os lados formam um triângulo.");
        } else {
            System.out.println("Os lados não formam um triângulo.");
        }
    }
}
