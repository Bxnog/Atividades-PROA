public class BombaRelogio {
    public void executar() {
        for (int segundo = 30; segundo >= 0; segundo--) {
            System.out.println(segundo);
        }
        System.out.println("EXPLOSÃO");
    }
}
