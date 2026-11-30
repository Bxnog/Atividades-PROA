import java.time.Year;
import java.util.Scanner;

public class Aposentadoria {
    public void executar() {
        Scanner input = new Scanner(System.in);
        int anoAtual = Year.now().getValue();
        System.out.print("Código do empregado: ");
        int codigo = input.nextInt();
        System.out.print("Ano de nascimento: ");
        int nascimento = input.nextInt();
        System.out.print("Ano de ingresso na empresa: ");
        int ingresso = input.nextInt();
        int idade = anoAtual - nascimento;
        int tempoTrabalho = anoAtual - ingresso;
        boolean podeAposentar = idade >= 65 || tempoTrabalho >= 30 || (idade >= 60 && tempoTrabalho >= 25);
        System.out.println("Empregado: " + codigo);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Tempo de trabalho: " + tempoTrabalho + " anos");
        System.out.println(podeAposentar ? "Requerer aposentadoria" : "Não requerer");
    }
}
