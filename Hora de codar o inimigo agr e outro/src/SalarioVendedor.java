import java.util.Scanner;

public class SalarioVendedor {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Número de carros vendidos: ");
        int quantidade = input.nextInt();
        System.out.print("Valor total das vendas: R$ ");
        double vendas = input.nextDouble();
        System.out.print("Salário fixo mensal (R$ 5000 se não houver outro valor): R$ ");
        double fixo = input.nextDouble();
        System.out.print("Comissão fixa por carro: R$ ");
        double comissaoPorCarro = input.nextDouble();
        double comissaoCarros = quantidade * comissaoPorCarro;
        double percentualVendas = vendas * 0.05;
        double salarioFinal = fixo + comissaoCarros + percentualVendas;
        System.out.printf("Vendas realizadas: %d carro(s), total de R$ %.2f%n", quantidade, vendas);
        System.out.printf("Salário fixo: R$ %.2f%n", fixo);
        System.out.printf("Comissão por carros: R$ %.2f%n", comissaoCarros);
        System.out.printf("Comissão de 5%% das vendas: R$ %.2f%n", percentualVendas);
        System.out.printf("Salário final: R$ %.2f%n", salarioFinal);
    }
}
