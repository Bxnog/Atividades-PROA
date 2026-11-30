import java.util.Scanner;

public class MediaAlunos {
    public void executar() {
        Scanner input = new Scanner(System.in);
        int aprovados = 0;
        String resposta;
        do {
            double soma = 0;
            for (int i = 1; i <= 6; i++) {
                System.out.print("Nota " + i + ": ");
                soma += input.nextDouble();
            }
            double media = soma / 6;
            System.out.println("Média final: " + media);
            if (media >= 6.5) aprovados++;
            input.nextLine(); // Consome a quebra de linha que ficou após nextDouble().
            System.out.print("Calcular a média de outro aluno? Sim/Não? ");
            resposta = input.nextLine().trim();
        } while (resposta.equalsIgnoreCase("S") || resposta.equalsIgnoreCase("Sim"));
        System.out.println("Alunos aprovados: " + aprovados);
    }
}
