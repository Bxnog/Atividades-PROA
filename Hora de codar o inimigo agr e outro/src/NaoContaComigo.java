public class NaoContaComigo {
    public void executar() {
        for (int grupo = 1; grupo <= 20; grupo++) {
            System.out.print("(" + grupo + ", ");
            for (int numero = 1; numero <= 10; numero++) {
                System.out.print(numero + (numero < 10 ? " " : ""));
            }
            System.out.println(")");
        }
    }
}
