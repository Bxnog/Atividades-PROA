import java.util.Scanner;

public class JornadaTrabalho {
    public void executar() {
        Scanner input = new Scanner(System.in);
        System.out.print("Horas trabalhadas no mês: ");
        double horas = input.nextDouble();
        System.out.print("Salário por hora: R$ ");
        double valorHora = input.nextDouble();
        double horasRegulares = Math.min(horas, 160); // 40 horas semanais por 4 semanas.
        double horasExtras = Math.max(0, horas - 160);
        double salario = horasRegulares * valorHora + horasExtras * valorHora * 1.5;
        System.out.printf("Horas regulares: %.2f | horas extras: %.2f%n", horasRegulares, horasExtras);
        System.out.printf("Salário total: R$ %.2f%n", salario);
    }
}
