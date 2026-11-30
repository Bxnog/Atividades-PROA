import java.util.Scanner;

public class Paralelogramo {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Base do paralelogramo: ");
        double base = input.nextDouble();
        System.out.print("Altura: ");
        double altura = input.nextDouble();
        System.out.println("Área: " + (base * altura));
    }
}
