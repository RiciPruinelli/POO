public class Streaming {
    public String usuario;
    public String plano;
    public float mensalidade;
    public boolean ativo;
    public String ultimoFilmeAssistido;

    public Streaming(String usuario, String plano) {
        this.usuario = usuario;
        this.plano = plano;
        this.ativo = true;
        this.ultimoFilmeAssistido = ""; // Inicia como texto vazio

        // Usamos um Switch para validar a regra da mensalidade baseada no plano escolhido
        switch(plano) {
            case "Básico":
                this.mensalidade = 25.90f;
                break;
            case "Premium":
                this.mensalidade = 45.90f;
                break;
            case "Família":
                this.mensalidade = 60.90f;
                break;
            default:
                this.mensalidade = 0.0f;
                System.out.println("Plano inválido.");
        }
    }

    public void assistirFilme(String nomeFilme) {
        if (this.ativo) {
            this.ultimoFilmeAssistido = nomeFilme;
            System.out.println("Assistindo: " + nomeFilme);
        } else {
            System.out.println("Erro: Pagamento pendente. Por favor, pague a fatura para assistir.");
        }
    }

    public void cancelarAssinatura() {
        this.ativo = false;
        System.out.println("Assinatura de " + this.usuario + " cancelada.");
    }

    public String toString() {
        String textoStatus = this.ativo ? "Ativo" : "Suspenso";
        return "Usuário: " + this.usuario + " | Plano: " + this.plano +
                " | Mensalidade: R$ " + this.mensalidade + " | Último Filme: " +
                (this.ultimoFilmeAssistido.isEmpty() ? "Nenhum" : this.ultimoFilmeAssistido) +
                " | Status: " + textoStatus;
    }
}