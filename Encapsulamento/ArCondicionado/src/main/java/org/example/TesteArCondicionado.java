public class TesteArCondicionado {
    public static void main(String[] args) {

        ArCondicionado ar = new ArCondicionado("LG", "Inverter", 10, true);

        System.out.println("Estado atual: " + ar);

        System.out.println("\nTentando ativar o Turbo:");
        ar.ativarModoTurbo();

        System.out.println("Estado final: " + ar);
    }
}