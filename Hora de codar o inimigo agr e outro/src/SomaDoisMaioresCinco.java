import java.util.Arrays;
import java.util.Scanner;

public class SomaDoisMaioresCinco {
    public void executar() {
        Scanner input = new Scanner(System.in);
        double[] valores = new double[5];
        for (int i = 0; i < valores.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º valor: ");
            valores[i] = input.nextDouble();
        }
        Arrays.sort(valores);
        System.out.println("Soma dos dois maiores: " + (valores[3] + valores[4]));
    }
}
