import java.util.ArrayList;

public class GerenciadorNotificacoes {
    public static void main(String[] args) {

        ArrayList<CanalNotificacao> listaNotificacoes = new ArrayList<>();


        listaNotificacoes.add(new Email("joao@email.com", "Olá, sua fatura chegou!", "Fatura Mensal"));
        listaNotificacoes.add(new SMS("Maria Silva", "Seu código de verificação é 4582", 991234567));
        listaNotificacoes.add(new WhatsApp("Carlos", "Bora jogar bola?", "Entregue"));

        System.out.println("--- Iniciando Envio de Notificações --- \n");

        for (CanalNotificacao canal : listaNotificacoes) {
            canal.enviar(); // Chama o método específico de cada classe filha
        }
    }
}