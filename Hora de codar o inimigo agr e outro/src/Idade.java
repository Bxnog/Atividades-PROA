import java.util.Scanner;

public class Idade {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = input.nextLine();
        System.out.print("Digite sua idade: ");
        int idade = input.nextInt();
        System.out.println("Olá, " + nome + ", sua idade é " + idade);
    }
}
