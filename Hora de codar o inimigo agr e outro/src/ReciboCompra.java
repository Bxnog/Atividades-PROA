import java.util.Scanner;

public class ReciboCompra {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Nome do produto: ");
        String produto = input.nextLine();
        System.out.print("Quantidade: ");
        int quantidade = input.nextInt();
        System.out.print("Preço unitário: R$ ");
        double preco = input.nextDouble();
        double venda = quantidade * preco;
        double taxaDesconto = quantidade <= 5 ? 0.02 : quantidade <= 10 ? 0.03 : 0.05;
        double desconto = venda * taxaDesconto;
        double imposto = venda * 0.20;
        // O total segue a fórmula do enunciado: venda menos desconto.
        double total = venda - desconto;
        System.out.println("\n------ RECIBO ------");
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Preço unitário: R$ %.2f%n", preco);
        System.out.printf("Valor da venda: R$ %.2f%n", venda);
        System.out.printf("Desconto (%.0f%%): R$ %.2f%n", taxaDesconto * 100, desconto);
        System.out.printf("Imposto informado (20%%): R$ %.2f%n", imposto);
        System.out.printf("Total a pagar: R$ %.2f%n", total);
        System.out.println("--------------------");
    }
}
