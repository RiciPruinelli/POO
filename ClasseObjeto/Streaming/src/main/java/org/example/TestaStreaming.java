public class TestaStreaming {
    public static void main(String[] args) {
        Streaming conta = new Streaming("Carlos", "Premium");
        System.out.println(conta.toString()); // Verifica estado inicial

        conta.assistirFilme("Matrix"); // Testa assistir filme
        System.out.println(conta.toString()); // Verifica se o último filme gravou

        conta.cancelarAssinatura(); // Desativa a conta
        conta.assistirFilme("O Senhor dos Anéis"); // Deve ser bloqueado pela falta de pagamento
    }
}