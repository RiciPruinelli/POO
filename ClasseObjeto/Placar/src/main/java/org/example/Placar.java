public class Placar {
    public String nomeTimeCasa;
    public String nomeTimeVisitante;
    public int pontosCasa;
    public int pontosVisitante;
    public int periodoQuarto;

    public Placar(String nomeTimeCasa, String nomeTimeVisitante) {
        this.nomeTimeCasa = nomeTimeCasa;
        this.nomeTimeVisitante = nomeTimeVisitante;
        this.pontosCasa = 0;
        this.pontosVisitante = 0;
        this.periodoQuarto = 1; // O jogo sempre inicia no primeiro quarto
    }

    public void registrarPonto(String time, int tipo) {
        // Valida se o tipo de ponto é válido nas regras do basquete
        if(tipo != 1 && tipo != 2 && tipo != 3) {
            System.out.println("Tipo de ponto inválido! Apenas 1, 2 ou 3.");
            return; // Interrompe a execução deste método aqui
        }

        // Verifica para qual time vai o ponto
        if (time.equalsIgnoreCase("casa")) {
            this.pontosCasa += tipo;
            System.out.println("Ponto para " + this.nomeTimeCasa + "! +" + tipo);
        } else if (time.equalsIgnoreCase("visitante")) {
            this.pontosVisitante += tipo;
            System.out.println("Ponto para " + this.nomeTimeVisitante + "! +" + tipo);
        } else {
            System.out.println("Erro: Time não identificado (use 'casa' ou 'visitante').");
        }
    }

    public void proximoQuarto() {
        if (this.periodoQuarto < 4) {
            this.periodoQuarto++;
            System.out.println("Iniciando o quarto " + this.periodoQuarto + "!");
        } else {
            System.out.println("Fim de jogo! O período já está no 4º quarto.");
        }
    }

    public String toString() {
        return this.nomeTimeCasa + " [" + this.pontosCasa + "] x [" +
                this.pontosVisitante + "] " + this.nomeTimeVisitante +
                " - Período: " + this.periodoQuarto;
    }
}