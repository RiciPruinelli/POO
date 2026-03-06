public class TestaConta {
    public static void main(String[] args) {
        // Testes do Cliente 1
        Conta c1 = new Conta(123, 1, "João Silva");
        c1.depositar(500.0f);
        c1.sacar(200.0f);
        System.out.println(c1.toString());

        System.out.println("-------------------------");

        // Testes da Cliente 2
        Conta c2 = new Conta(456, 1, "Maria Souza");
        c2.sacar(50.0f); // Esperado: Erro de saldo

        System.out.println("-------------------------");

        // Teste de Encerramento
        c1.encerrarConta(); // Esperado: Aviso de necessidade de saque
        c1.sacar(300.0f); // Sacando o restante
        c1.encerrarConta(); // Esperado: Sucesso
        System.out.println(c1.toString()); // Verifica se está "Encerrada"
    }
}