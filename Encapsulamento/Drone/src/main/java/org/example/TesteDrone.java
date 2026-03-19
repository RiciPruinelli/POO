public class TesteDrone {
    public static void main(String[] args) {
        Drone meuDrone = new Drone("Phantom-X", 100);

        System.out.println("Iniciando: " + meuDrone);

        meuDrone.decolar();

        System.out.println("Subindo 50 metros...");
        meuDrone.subir(50);
        System.out.println(meuDrone);

        System.out.println("\nTentando subir mais 100 metros (vai ultrapassar 120m):");
        meuDrone.subir(100);

        System.out.println("Estado final: " + meuDrone);
    }
}