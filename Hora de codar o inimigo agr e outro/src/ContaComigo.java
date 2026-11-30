public class ContaComigo {
    public void executar() {
        for (int grupo = 1; grupo <= 20; grupo++) {
            int inicio = (grupo - 1) * 10 + 1;
            int fim = grupo * 10;
            System.out.print("(" + grupo + ", ");
            for (int numero = inicio; numero <= fim; numero++) {
                System.out.print(numero + (numero < fim ? " " : ""));
            }
            System.out.println(")");
        }
    }
}
