import java.util.Scanner;

public class Clarice {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = input.nextLine();
        System.out.println("Olá, " + nome);
    }
}
