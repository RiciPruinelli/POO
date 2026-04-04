public class TesteVeiculos {
    public static void main(String[] args) {
        // Criando variável do tipo Veiculo (Polimorfismo)
        Veiculo meuVeiculo;

        // Apontando para um Avião
        meuVeiculo = new Aviao("Boeing", "747", 900, 11000);
        meuVeiculo.mover();
        meuVeiculo.abastecer();

        System.out.println("--------------------");

        // Mudando para apontar para um Carro Elétrico
        meuVeiculo = new CarroEletrico("BYD", "Seal", 120, 500);
        meuVeiculo.mover();
        meuVeiculo.abastecer();
    }
}