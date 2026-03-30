public class TestaBasquete {
    public static void main(String[] args) {
        Atleta a1 = new Atleta(7, "Elinho", "Armador");
        Time franca = new Time(1, "Sesi Franca", "Helinho Garcia");

        franca.contratarAtleta(a1);

        System.out.println("Anulando o objeto Time...");
        franca = null;

        // O atleta continua existindo porque foi criado fora do time (Agregação)
        System.out.println("O atleta " + a1.getNome() + " ainda existe no sistema.");
    }
}