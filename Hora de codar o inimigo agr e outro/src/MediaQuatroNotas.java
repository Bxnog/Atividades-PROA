import java.util.Scanner;

public class MediaQuatroNotas {
    public void executar() {
        Scanner input = new Scanner(System.in);
        double soma = 0;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Digite a " + i + "ª nota: ");
            soma += input.nextDouble();
        }
        double media = soma / 4;
        System.out.println("Média do semestre: " + media);
        if (media >= 6) System.out.println("PARABÉNS! Você foi aprovado!");
    }
}
