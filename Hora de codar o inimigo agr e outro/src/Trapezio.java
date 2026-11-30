import java.util.Scanner;

public class Trapezio {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Base maior: ");
        double maior = input.nextDouble();
        System.out.print("Base menor: ");
        double menor = input.nextDouble();
        System.out.print("Altura: ");
        double altura = input.nextDouble();
        System.out.println("Área: " + ((maior + menor) * altura / 2));
    }
}
