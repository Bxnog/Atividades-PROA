import java.util.Scanner;

public class Votacao {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Total de eleitores: ");
        double total = input.nextDouble();
        System.out.print("Votos brancos: ");
        double brancos = input.nextDouble();
        System.out.print("Votos válidos: ");
        double validos = input.nextDouble();
        System.out.print("Votos nulos: ");
        double nulos = input.nextDouble();
        if (total <= 0) {
            System.out.println("O total de eleitores deve ser maior que zero.");
            return;
        }
        System.out.printf("Brancos: %.2f%% do total%n", brancos / total * 100);
        System.out.printf("Válidos: %.2f%% do total%n", validos / total * 100);
        System.out.printf("Nulos: %.2f%% do total%n", nulos / total * 100);
    }
}
