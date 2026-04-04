public class TestaVetorPolimorfico {
    public static void main(String[] args) {
        // Criando vetor de tamanho 4 do tipo pai
        Desenvolvedor[] devs = new Desenvolvedor[4];

        // Preenchendo o vetor com diferentes tipos
        devs[0] = new Junior("Riciotti", 3000.00);
        devs[1] = new Pleno("Ana Silva", 6000.00);
        devs[2] = new Senior("Carlos Mestre", 12000.00);
        devs[3] = new Desenvolvedor("Estagiário Genérico", 1500.00);

        // Percorrendo o vetor (Foreach)
        for (Desenvolvedor d : devs) {
            d.codar();
            System.out.println("Bônus: R$ " + d.calcularBonus());
            System.out.println(d.toString());
            System.out.println("-------------------------");
        }
    }
}