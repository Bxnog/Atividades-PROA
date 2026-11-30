import java.util.Scanner;

public class MediaIntervalo {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Primeiro número inteiro: ");
        int primeiro = input.nextInt();
        System.out.print("Segundo número inteiro (maior que o primeiro): ");
        int segundo = input.nextInt();
        long soma = 0;
        int quantidade = 0;
        for (int numero = primeiro; numero <= segundo; numero++) {
            soma += numero;
            quantidade++;
        }
        System.out.println("Média dos inteiros no intervalo: " + ((double) soma / quantidade));
    }
}
