import java.util.Scanner;

public class CustoCarro {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Custo de fábrica: R$ ");
        double fabrica = input.nextDouble();
        double distribuidor = fabrica * 0.28;
        double impostos = fabrica * 0.45;
        System.out.printf("Custo final ao consumidor: R$ %.2f%n", fabrica + distribuidor + impostos);
    }
}
