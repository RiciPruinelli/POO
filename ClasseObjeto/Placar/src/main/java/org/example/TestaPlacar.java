public class TestaPlacar {
    public static void main(String[] args) {
        Placar jogo = new Placar("Sesi Franca", "Bauru Basket");

        System.out.println(jogo.toString()); // Estado inicial

        // Cestas ocorrendo no jogo
        jogo.registrarPonto("casa", 3);
        jogo.registrarPonto("visitante", 2);
        jogo.registrarPonto("casa", 1);

        System.out.println(jogo.toString()); // Placar atualizado

        jogo.proximoQuarto(); // Avança para o quarto 2
        jogo.proximoQuarto(); // Avança para o quarto 3
        jogo.proximoQuarto(); // Avança para o quarto 4
        jogo.proximoQuarto(); // Tenta avançar para o 5º, avisando o fim do jogo
    }
}