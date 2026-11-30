import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class InvertendoTudo {
    public void executar() {
        Scanner input = new Scanner(System.in);
        String[] valores = new String[12];
        List<String> numeros = new ArrayList<>();
        List<String> textos = new ArrayList<>();

        for (int i = 0; i < valores.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º valor: ");
            valores[i] = input.nextLine().trim();
            if (valores[i].matches("-?\\d+(\\.\\d+)?")) numeros.add(valores[i]);
            else textos.add(valores[i]);
        }

        // Troca os extremos até chegar ao meio, invertendo o vetor original.
        for (int esquerda = 0; esquerda < valores.length / 2; esquerda++) {
            int direita = valores.length - 1 - esquerda;
            String temporario = valores[esquerda];
            valores[esquerda] = valores[direita];
            valores[direita] = temporario;
        }
        Collections.reverse(numeros);
        Collections.reverse(textos);
        System.out.println("Vetor invertido: " + String.join(", ", valores));
        System.out.println("Separado por tipo: " + String.join(", ", numeros)
                + " - " + String.join(", ", textos));
    }
}
