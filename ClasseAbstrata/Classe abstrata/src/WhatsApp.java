public class WhatsApp extends CanalNotificacao {
    private String statusLeitura;

    public WhatsApp(String destinatario, String mensagem, String statusLeitura) {
        super(destinatario, mensagem); // Passa os dados para o pai
        this.statusLeitura = statusLeitura;
    }

    @Override
    public void enviar() {
        System.out.println("Enviando Zap para " + destinatario + "... Mensagem: " + mensagem);
    }
}