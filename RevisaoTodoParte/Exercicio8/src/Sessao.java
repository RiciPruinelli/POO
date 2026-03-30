import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Sessao {
    private int id;
    private LocalDateTime horario;
    private int sala;
    private Filme filme; // Agregação
    private ArrayList<Ingresso> ingressos; // Composição

    public Sessao(int id, LocalDateTime horario, int sala) {
        this.id = id;
        this.horario = horario;
        this.sala = sala;
        this.ingressos = new ArrayList<>();
    }

    public void vincularFilme(Filme f) {
        this.filme = f;
    }

    public void venderIngresso(int id, String assento, String tipo, float preco) {
        // Objeto criado dentro da sessão
        Ingresso novoIngresso = new Ingresso(id, assento, tipo, preco);
        this.ingressos.add(novoIngresso);
    }

    public void exibirDadosSessao() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("------------------------------------");
        System.out.println("SESSÃO ID: " + id + " | SALA: " + sala);
        System.out.println("DATA/HORA: " + horario.format(fmt));
        System.out.println("FILME: " + (filme != null ? filme.toString() : "Nenhum filme vinculado"));
        System.out.println("INGRESSOS VENDIDOS:");
        for (Ingresso i : ingressos) {
            System.out.println("  " + i.toString());
        }
        System.out.println("------------------------------------");
    }
}