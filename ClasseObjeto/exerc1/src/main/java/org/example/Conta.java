public class Conta {
    public int numeroConta;
    public int agencia;
    public String nomeCliente;
    public float saldo;
    public boolean status;


    public Conta(int numeroConta, int agencia, String nomeCliente) {
        // "this" refere-se ao atributo desta classe, recebendo o valor do parâmetro
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.nomeCliente = nomeCliente;
        this.saldo = 0.0f; // Regra: Saldo inicia zerado
        this.status = true; // Regra: Conta inicia ativa
    }

    public void depositar(float valor) {
        if (this.status) { // Equivalente a this.status == true
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado. Novo saldo: R$ " + this.saldo);
        } else {
            System.out.println("Erro: Não é possível depositar. Conta inativa.");
        }
    }

    public void sacar(float valor) {
        if (!this.status) { // Verifica se o status é falso
            System.out.println("Erro: Conta inativa.");
        } else if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " aprovado. Saldo restante: R$ " + this.saldo);
        } else {
            System.out.println("Erro: Saldo insuficiente. Saldo atual: R$ " + this.saldo);
        }
    }

    public void encerrarConta() {
        if (this.saldo == 0) {
            this.status = false;
            System.out.println("Conta encerrada com sucesso.");
        } else {
            System.out.println("Aviso: Você precisa sacar o valor de R$ " + this.saldo + " antes de encerrar a conta.");
        }
    }

    public String toString() {
        String textoStatus = this.status ? "Ativa" : "Encerrada";
        return "Conta: " + this.numeroConta + " | Agência: " + this.agencia +
                " | Cliente: " + this.nomeCliente + " | Saldo: R$ " + this.saldo +
                " | Status: " + textoStatus;
    }
}